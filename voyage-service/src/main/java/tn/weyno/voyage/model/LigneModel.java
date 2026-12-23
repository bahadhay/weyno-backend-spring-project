package tn.weyno.voyage.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@JsonIgnoreProperties(ignoreUnknown = true)   // ignore les champs en plus (ex. stations)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LigneModel {
    private Long id;
    private String numero;
    private String nom;
    private String depart;
    private String arrivee;
}
