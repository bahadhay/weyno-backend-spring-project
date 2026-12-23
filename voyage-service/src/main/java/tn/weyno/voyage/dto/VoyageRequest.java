package tn.weyno.voyage.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

/** Données envoyées par l'admin pour programmer un voyage. */
public record VoyageRequest(
        Long busId,
        Long ligneId,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm") LocalDateTime heureDepart) { }
