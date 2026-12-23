package tn.weyno.ligne.service;

import lombok.AllArgsConstructor;
import tn.weyno.ligne.entity.Ligne;
import tn.weyno.ligne.entity.Station;
import tn.weyno.ligne.exception.RessourceIntrouvableException;
import tn.weyno.ligne.repository.LigneRepository;
import tn.weyno.ligne.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceLigne implements IServiceLigne {

    private final LigneRepository ligneRepository;
    private final StationRepository stationRepository;

    @Override
    public List<Ligne> getAll() { return ligneRepository.findAll(); }

    @Override
    public Ligne getById(Long id) {
        return ligneRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Ligne " + id + " introuvable"));
    }

    @Override
    public Ligne ajouter(Ligne ligne) {
        ligne.setId(null);
        return ligneRepository.save(ligne);
    }

    @Override
    public Ligne ajouterStation(Long ligneId, Station station) {
        Ligne ligne = getById(ligneId);
        station.setId(null);
        station.setLigne(ligne);                       // côté propriétaire de l'association
        station.setOrdre(ligne.getStations().size() + 1); // la station est ajoutée en fin de ligne
        stationRepository.save(station);
        return getById(ligneId);
    }
}
