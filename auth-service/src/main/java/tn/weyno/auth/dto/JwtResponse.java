package tn.weyno.auth.dto;

import java.util.List;

/** Réponse du sign in : le token à envoyer ensuite dans Authorization: Bearer <token>. */
public record JwtResponse(String token, String type, String username, List<String> roles) { }
