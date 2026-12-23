package tn.weyno.ligne.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

/** Un arrêt d'une ligne. */
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Station {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private Integer ordre;      // 1, 2, 3...
    private Double latitude;
    private Double longitude;

    @ManyToOne
    @JoinColumn(name = "ligne_id")
    @JsonIgnore                 // évite la boucle infinie Ligne -> Station -> Ligne en JSON
    private Ligne ligne;
}
