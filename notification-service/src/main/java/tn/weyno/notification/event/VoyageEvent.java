package tn.weyno.notification.event;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class VoyageEvent {
    private Long voyageId;
    private Long ligneId;
    private String ligneNumero;
    private String busMatricule;
    private String type;
    private Integer minutesRetard;
    private LocalDateTime dateHeure;
}
