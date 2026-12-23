package tn.weyno.bus.service;

import tn.weyno.bus.dto.BusDTO;
import java.util.List;

public interface IServiceBus {
    List<BusDTO> getAll();
    BusDTO getById(Long id);
    BusDTO ajouter(BusDTO dto);
    BusDTO changerEtat(Long id, String etat);
}
