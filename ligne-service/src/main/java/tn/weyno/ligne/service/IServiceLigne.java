package tn.weyno.ligne.service;

import tn.weyno.ligne.entity.Ligne;
import tn.weyno.ligne.entity.Station;
import java.util.List;

public interface IServiceLigne {
    List<Ligne> getAll();
    Ligne getById(Long id);
    Ligne ajouter(Ligne ligne);
    Ligne ajouterStation(Long ligneId, Station station);
}
