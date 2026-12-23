package tn.weyno.voyage.event;

import lombok.*;
import java.time.LocalDateTime;

/** Contenu du message publié à chaque départ ou retard. */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class VoyageEvent {
    private Long voyageId;
    private Long ligneId;
    private String ligneNumero;
    private String busMatricule;
    private String type;            // "RETARD" ou "DEPART"
    private Integer minutesRetard;
    private LocalDateTime dateHeure;
}
