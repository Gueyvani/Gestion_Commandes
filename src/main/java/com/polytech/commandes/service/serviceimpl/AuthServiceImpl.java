package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.LoginRequestDto;
import com.polytech.commandes.dto.request.RegisterRequestDto;
import com.polytech.commandes.dto.response.AuthResponseDto;
import com.polytech.commandes.entity.Role;
import com.polytech.commandes.entity.Token;
import com.polytech.commandes.entity.Utilisateur;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.repository.RoleRepository;
import com.polytech.commandes.repository.TokenRepository;
import com.polytech.commandes.repository.UtilisateurRepository;
import com.polytech.commandes.security.JwtService;
import com.polytech.commandes.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final RoleRepository roleRepository;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Inscription utilisateur.
     */
    @Override
    public AuthResponseDto register(RegisterRequestDto request) {

        if (utilisateurRepository.existsByUsername(
                request.getUsername())) {

            throw new BusinessException(
                    "Ce nom d'utilisateur existe déjà");
        }

        if (utilisateurRepository.existsByEmail(
                request.getEmail())) {

            throw new BusinessException(
                    "Cet email existe déjà");
        }

        Role role = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "ROLE_USER introuvable"));

        Utilisateur utilisateur = Utilisateur.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()))
                .enabled(true)
                .build();

        utilisateur.getRoles().add(role);

        utilisateur = utilisateurRepository.save(utilisateur);

        String jwtToken =
                jwtService.generateToken(utilisateur);

        Token token = Token.builder()
                .token(jwtToken)
                .utilisateur(utilisateur)
                .expiredDate(
                        new Date(
                                System.currentTimeMillis()
                                        + 86400000
                        )
                )
                .revoked(false)
                .build();

        tokenRepository.save(token);

        return AuthResponseDto.builder()
                .token(jwtToken)
                .username(utilisateur.getUsername())
                .role(role.getName())
                .build();
    }

    /**
     * Authentification utilisateur.
     */
    @Override
    public AuthResponseDto login(LoginRequestDto request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Utilisateur utilisateur =
                utilisateurRepository
                        .findByUsername(
                                request.getUsername())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Utilisateur introuvable"));

        String jwtToken =
                jwtService.generateToken(utilisateur);

        Token token = Token.builder()
                .token(jwtToken)
                .utilisateur(utilisateur)
                .expiredDate(
                        new Date(
                                System.currentTimeMillis()
                                        + 86400000
                        )
                )
                .revoked(false)
                .build();

        tokenRepository.save(token);

        String role = utilisateur.getRoles()
                .stream()
                .findFirst()
                .map(Role::getName)
                .orElse("ROLE_USER");

        return AuthResponseDto.builder()
                .token(jwtToken)
                .username(utilisateur.getUsername())
                .role(role)
                .build();
    }

    /**
     * Déconnexion utilisateur.
     */
    @Override
    public void logout(String tokenValue) {

        Token token = tokenRepository.findByToken(tokenValue)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Token introuvable"));

        token.setRevoked(true);

        tokenRepository.save(token);
    }
}