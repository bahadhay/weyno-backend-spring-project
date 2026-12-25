package tn.weyno.gateway.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Filtre exécuté pour TOUTE requête passant par la gateway.
 * - GET et /auth-service/** : publics (consultation, inscription, connexion)
 * - toutes les autres requêtes (POST, PUT, DELETE) : JWT valide avec le rôle ADMIN obligatoire
 */
@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Value("${jwt.secret}")
    private String secret;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        HttpMethod methode = exchange.getRequest().getMethod();

        // 1. Requêtes publiques : on laisse passer
        //    OPTIONS = requête "preflight" CORS envoyée par le navigateur (application Flutter web)
        //    avant un PUT/POST avec token : elle ne contient jamais le token, il faut la laisser passer.
        if (path.startsWith("/auth-service/") || HttpMethod.GET.equals(methode)
                || HttpMethod.OPTIONS.equals(methode)) {
            return chain.filter(exchange);
        }

        // 2. Lecture de l'en-tête Authorization: Bearer <token>
        String header = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (header == null || !header.startsWith("Bearer ")) {
            return refuser(exchange, HttpStatus.UNAUTHORIZED);       // 401 : pas de token
        }
        String token = header.substring(7);

        try {
            // 3. Vérification de la signature et de la date d'expiration
            Claims claims = Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            // 4. Vérification du rôle
            List<?> roles = claims.get("roles", List.class);
            if (roles == null || !roles.contains("ADMIN")) {
                return refuser(exchange, HttpStatus.FORBIDDEN);      // 403 : pas ADMIN
            }
        } catch (JwtException | IllegalArgumentException e) {
            return refuser(exchange, HttpStatus.UNAUTHORIZED);       // 401 : token invalide ou expiré
        }
        return chain.filter(exchange);
    }

    private Mono<Void> refuser(ServerWebExchange exchange, HttpStatus statut) {
        exchange.getResponse().setStatusCode(statut);
        return exchange.getResponse().setComplete();
    }

    /** Exécuté avant le routage. */
    @Override
    public int getOrder() {
        return -1;
    }
}
