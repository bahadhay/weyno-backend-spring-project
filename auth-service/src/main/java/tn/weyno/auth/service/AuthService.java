package tn.weyno.auth.service;

import lombok.AllArgsConstructor;
import tn.weyno.auth.dto.JwtResponse;
import tn.weyno.auth.dto.SigninRequest;
import tn.weyno.auth.dto.SignupRequest;
import tn.weyno.auth.entity.Role;
import tn.weyno.auth.entity.User;
import tn.weyno.auth.repository.RoleRepository;
import tn.weyno.auth.repository.UserRepository;
import tn.weyno.auth.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /** SIGN UP : crée l'utilisateur avec un mot de passe haché et son rôle. */
    public void signup(SignupRequest req) {
        if (userRepository.existsByUsername(req.username()))
            throw new IllegalArgumentException("Ce nom d'utilisateur existe déjà");
        String nomRole = req.role() == null ? "PASSAGER" : req.role().toUpperCase();
        Role role = roleRepository.findByNom(nomRole)
                .orElseThrow(() -> new IllegalArgumentException("Rôle inconnu : " + nomRole));
        User user = new User(null, req.username(), req.email(),
                passwordEncoder.encode(req.password()), new HashSet<>(Set.of(role)));
        userRepository.save(user);
    }

    /** SIGN IN : vérifie le mot de passe puis génère le JWT. */
    public JwtResponse signin(SigninRequest req) {
        User user = userRepository.findByUsername(req.username())
                .orElseThrow(() -> new IllegalArgumentException("Identifiants incorrects"));
        if (!passwordEncoder.matches(req.password(), user.getPassword()))
            throw new IllegalArgumentException("Identifiants incorrects");
        List<String> roles = user.getRoles().stream().map(Role::getNom).toList();
        return new JwtResponse(jwtService.generer(user.getUsername(), roles), "Bearer", user.getUsername(), roles);
    }
}
