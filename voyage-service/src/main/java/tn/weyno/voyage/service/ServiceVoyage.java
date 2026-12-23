package tn.weyno.voyage.service;

import feign.FeignException;
import lombok.AllArgsConstructor;
import tn.weyno.voyage.clients.BusRestClient;
import tn.weyno.voyage.clients.LigneRestClient;
import tn.weyno.voyage.dto.VoyageRequest;
import tn.weyno.voyage.entity.EtatVoyage;
import tn.weyno.voyage.entity.Voyage;
import tn.weyno.voyage.exception.RessourceIntrouvableException;
import tn.weyno.voyage.model.BusModel;
import tn.weyno.voyage.repository.VoyageRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import tn.weyno.voyage.config.RabbitConfig;
import tn.weyno.voyage.event.VoyageEvent;

import java.time.LocalDateTime;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceVoyage implements IServiceVoyage {

    private final VoyageRepository voyageRepository;
    private final BusRestClient busRestClient;
    private final LigneRestClient ligneRestClient;
    // Communication ASYNCHRONE : envoi de messages à RabbitMQ
    private final RabbitTemplate rabbitTemplate;

    /** Complète un voyage avec son bus et sa ligne (appels synchrones Feign). */
    private Voyage enrichir(Voyage v) {
        v.setBus(busRestClient.getBusById(v.getBusId()));
        v.setLigne(ligneRestClient.getLigneById(v.getLigneId()));
        return v;
    }

    @Override
    public List<Voyage> getAll() {
        return voyageRepository.findAllByOrderByHeureDepartAsc().stream().map(this::enrichir).toList();
    }

    @Override
    public Voyage getById(Long id) {
        return enrichir(voyageRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Voyage " + id + " introuvable")));
    }

    @Override
    public List<Voyage> getByLigne(Long ligneId) {
        return voyageRepository.findByLigneIdOrderByHeureDepartAsc(ligneId).stream().map(this::enrichir).toList();
    }

    /**
     * R1 : le bus doit exister et être EN_SERVICE, la ligne doit exister.
     * R2 : le bus ne doit pas déjà avoir un voyage à la même heure.
     * Ces vérifications utilisent la communication SYNCHRONE (OpenFeign).
     */
    @Override
    public Voyage programmer(VoyageRequest req) {
        BusModel bus;
        try {
            bus = busRestClient.getBusById(req.busId());
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Le bus " + req.busId() + " n'existe pas");
        }
        if (!"EN_SERVICE".equals(bus.getEtat()))
            throw new IllegalArgumentException("Le bus " + bus.getMatricule() + " n'est pas disponible (" + bus.getEtat() + ")");

        try {
            ligneRestClient.getLigneById(req.ligneId());
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("La ligne " + req.ligneId() + " n'existe pas");
        }

        if (voyageRepository.existsByBusIdAndHeureDepart(req.busId(), req.heureDepart()))
            throw new IllegalArgumentException("Ce bus a déjà un voyage à cette heure");

        Voyage v = new Voyage(null, req.busId(), req.ligneId(), req.heureDepart(), EtatVoyage.PLANIFIE, 0, null, null);
        return enrichir(voyageRepository.save(v));
    }

    @Override
    public Voyage changerEtat(Long id, String etat, Integer minutes) {
        Voyage v = voyageRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Voyage " + id + " introuvable"));
        EtatVoyage nouvelEtat = EtatVoyage.valueOf(etat);
        // R4 : un retard doit avoir un nombre de minutes > 0
        if (nouvelEtat == EtatVoyage.RETARD && (minutes == null || minutes <= 0))
            throw new IllegalArgumentException("Indiquer le nombre de minutes de retard");
        v.setEtat(nouvelEtat);
        v.setMinutesRetard(nouvelEtat == EtatVoyage.RETARD ? minutes : 0);
        Voyage sauve = enrichir(voyageRepository.save(v));

        // R5 : un départ ou un retard est publié sur RabbitMQ (sans attendre de réponse)
        if (nouvelEtat == EtatVoyage.RETARD || nouvelEtat == EtatVoyage.EN_COURS) {
            String type = nouvelEtat == EtatVoyage.RETARD ? "RETARD" : "DEPART";
            String routingKey = nouvelEtat == EtatVoyage.RETARD ? RabbitConfig.RK_RETARD : RabbitConfig.RK_DEPART;
            VoyageEvent event = new VoyageEvent(sauve.getId(), sauve.getLigneId(),
                    sauve.getLigne().getNumero(), sauve.getBus().getMatricule(),
                    type, sauve.getMinutesRetard(), LocalDateTime.now());
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, routingKey, event);
        }
        return sauve;
    }
}
