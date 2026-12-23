package tn.weyno.voyage.service;

import tn.weyno.voyage.dto.VoyageRequest;
import tn.weyno.voyage.entity.Voyage;
import java.util.List;

public interface IServiceVoyage {
    List<Voyage> getAll();
    Voyage getById(Long id);
    List<Voyage> getByLigne(Long ligneId);
    Voyage programmer(VoyageRequest request);
    Voyage changerEtat(Long id, String etat, Integer minutes);
}
