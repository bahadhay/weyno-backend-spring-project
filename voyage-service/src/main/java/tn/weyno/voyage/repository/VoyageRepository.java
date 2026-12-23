package tn.weyno.voyage.repository;

import tn.weyno.voyage.entity.Voyage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface VoyageRepository extends JpaRepository<Voyage, Long> {
    // R2 : un bus ne peut pas avoir deux voyages à la même heure
    boolean existsByBusIdAndHeureDepart(Long busId, LocalDateTime heureDepart);
    List<Voyage> findByLigneIdOrderByHeureDepartAsc(Long ligneId);
    List<Voyage> findAllByOrderByHeureDepartAsc();
}
