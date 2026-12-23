package tn.weyno.ligne.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/** Une ligne de bus, ex. L12 Hay Riadh - Sahloul. */
@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Ligne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;   // "12"
    private String nom;      // "Hay Riadh - Sahloul"
    private String depart;
    private String arrivee;

    // Association 1 Ligne -> * Stations, triées dans l'ordre de passage
    @OneToMany(mappedBy = "ligne", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @OrderBy("ordre ASC")
    private List<Station> stations = new ArrayList<>();
}
