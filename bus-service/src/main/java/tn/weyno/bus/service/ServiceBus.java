package tn.weyno.bus.service;

import lombok.AllArgsConstructor;
import tn.weyno.bus.dto.BusDTO;
import tn.weyno.bus.entity.Bus;
import tn.weyno.bus.entity.EtatBus;
import tn.weyno.bus.exception.RessourceIntrouvableException;
import tn.weyno.bus.mapper.BusMapper;
import tn.weyno.bus.repository.BusRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Couche métier : ne reçoit et ne renvoie que des DTO. */
@Service
@AllArgsConstructor
public class ServiceBus implements IServiceBus {

    private final BusRepository busRepository;
    private final BusMapper busMapper;

    @Override
    public List<BusDTO> getAll() {
        return busRepository.findAll().stream().map(busMapper::toDTO).toList();
    }

    @Override
    public BusDTO getById(Long id) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Bus " + id + " introuvable"));
        return busMapper.toDTO(bus);
    }

    @Override
    public BusDTO ajouter(BusDTO dto) {
        // règle : deux bus ne peuvent pas avoir le même matricule
        if (busRepository.existsByMatricule(dto.getMatricule()))
            throw new IllegalArgumentException("Le matricule " + dto.getMatricule() + " existe déjà");
        dto.setId(null); // l'id est généré par la base
        return busMapper.toDTO(busRepository.save(busMapper.toEntity(dto)));
    }

    @Override
    public BusDTO changerEtat(Long id, String etat) {
        Bus bus = busRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Bus " + id + " introuvable"));
        bus.setEtat(EtatBus.valueOf(etat)); // ex. EN_MAINTENANCE
        return busMapper.toDTO(busRepository.save(bus));
    }
}
