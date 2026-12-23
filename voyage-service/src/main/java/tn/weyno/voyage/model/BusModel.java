package tn.weyno.voyage.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@JsonIgnoreProperties(ignoreUnknown = true)   // ignore les champs en plus (ex. stations)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BusModel {
    private Long id;
    private String matricule;
    private Integer capacite;
    private String marque;
    private String etat;
}
