package tn.weyno.ligne.repository;

import tn.weyno.ligne.entity.Ligne;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneRepository extends JpaRepository<Ligne, Long> { }
