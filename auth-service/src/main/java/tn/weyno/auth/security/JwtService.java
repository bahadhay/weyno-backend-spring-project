package tn.weyno.auth.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

/**
 * Génération du JWT : header (HS256) + payload (sub = username, roles, dates) + signature
 * calculée avec la clé secrète partagée avec la gateway (config-service).
 */
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey cle() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generer(String username, List<String> roles) {
        Date maintenant = new Date();
        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(maintenant)
                .expiration(new Date(maintenant.getTime() + expiration))
                .signWith(cle())
                .compact();
    }
}
