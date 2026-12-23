package tn.weyno.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Données d'inscription. role = "ADMIN" ou "PASSAGER". */
public record SignupRequest(
        @NotBlank String username,
        @Email String email,
        @Size(min = 6, message = "6 caractères minimum") String password,
        String role) { }
