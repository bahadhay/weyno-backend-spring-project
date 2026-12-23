package tn.weyno.auth.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import tn.weyno.auth.dto.JwtResponse;
import tn.weyno.auth.dto.SigninRequest;
import tn.weyno.auth.dto.SignupRequest;
import tn.weyno.auth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthRestController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> signup(@Valid @RequestBody SignupRequest req) {
        authService.signup(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Compte créé"));
    }

    @PostMapping("/signin")
    public JwtResponse signin(@RequestBody SigninRequest req) {
        return authService.signin(req);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> erreur(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
    }
}
