package tn.weyno.voyage.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import tn.weyno.voyage.model.BusModel;
import tn.weyno.voyage.model.LigneModel;

import java.time.LocalDateTime;

/**
 * Un départ programmé d'un bus sur une ligne.
 * Bus et Ligne sont dans d'autres microservices (autres bases) : on ne garde que leurs ids.
 */
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Voyage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long busId;
    private Long ligneId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private LocalDateTime heureDepart;

    @Enumerated(EnumType.STRING)
    private EtatVoyage etat;

    private Integer minutesRetard;

    // remplis à l'affichage grâce à OpenFeign, non stockés en base
    @Transient
    private BusModel bus;
    @Transient
    private LigneModel ligne;
}
