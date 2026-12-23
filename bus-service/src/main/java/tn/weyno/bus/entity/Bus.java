package tn.weyno.bus.entity;

import jakarta.persistence.*;
import lombok.*;

/** Un bus du parc de l'exploitant. Table "bus" créée par Flyway. */
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;              // Long (objet) et pas int : un id absent dans le JSON reste null

    private String matricule;     // ex. "123 TU 4567"
    private Integer capacite;     // nombre de places
    private String marque;

    @Enumerated(EnumType.STRING)  // stocké en texte : "EN_SERVICE"
    private EtatBus etat;
}
