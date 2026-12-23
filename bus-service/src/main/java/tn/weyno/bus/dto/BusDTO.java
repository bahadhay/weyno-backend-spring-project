package tn.weyno.bus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

/**
 * Pattern DTO : objet échangé entre la couche Présentation (controller)
 * et la couche Métier (service). L'entité JPA n'est jamais exposée directement.
 */
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BusDTO {
    private Long id;

    @NotBlank(message = "le matricule est obligatoire")
    private String matricule;

    @Positive(message = "la capacité doit être positive")
    private Integer capacite;

    private String marque;

    private String etat;          // "EN_SERVICE", "EN_MAINTENANCE", "HORS_SERVICE"
}
