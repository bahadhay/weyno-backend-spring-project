package tn.weyno.bus.repository;

import tn.weyno.bus.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Long> {
    boolean existsByMatricule(String matricule);
}
