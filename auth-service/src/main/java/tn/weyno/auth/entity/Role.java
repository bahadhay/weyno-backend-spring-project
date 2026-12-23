package tn.weyno.auth.entity;

import jakarta.persistence.*;
import lombok.*;

/** Rôle d'un utilisateur : ADMIN (gère le réseau) ou PASSAGER. */
@Entity
@Table(name = "roles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
}
