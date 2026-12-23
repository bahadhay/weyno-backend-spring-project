package tn.weyno.bus.mapper;

import tn.weyno.bus.dto.BusDTO;
import tn.weyno.bus.entity.Bus;
import tn.weyno.bus.entity.EtatBus;
import org.springframework.stereotype.Component;

/** Conversion Entité <-> DTO. */
@Component
public class BusMapper {

    public BusDTO toDTO(Bus bus) {
        return new BusDTO(bus.getId(), bus.getMatricule(), bus.getCapacite(),
                bus.getMarque(), bus.getEtat().name());
    }

    public Bus toEntity(BusDTO dto) {
        Bus bus = new Bus();
        bus.setId(dto.getId());
        bus.setMatricule(dto.getMatricule());
        bus.setCapacite(dto.getCapacite());
        bus.setMarque(dto.getMarque());
        // un nouveau bus est EN_SERVICE par défaut
        bus.setEtat(dto.getEtat() == null ? EtatBus.EN_SERVICE : EtatBus.valueOf(dto.getEtat()));
        return bus;
    }
}
