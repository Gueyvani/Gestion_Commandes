package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.UtilisateurRequestDto;
import com.polytech.commandes.dto.response.UtilisateurResponseDto;
import com.polytech.commandes.entity.Role;
import com.polytech.commandes.entity.Utilisateur;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.mapper.UtilisateurMapper;
import com.polytech.commandes.repository.RoleRepository;
import com.polytech.commandes.repository.UtilisateurRepository;
import com.polytech.commandes.service.UtilisateurService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UtilisateurServiceImpl
        implements UtilisateurService {

    /**
     * Repository utilisateur.
     */
    private final UtilisateurRepository repository;

    /**
     * Repository rôle.
     */
    private final RoleRepository roleRepository;

    /**
     * Encodeur de mot de passe.
     */
    private final PasswordEncoder passwordEncoder;

    /**
     * Mapper Entity -> DTO.
     */
    private final UtilisateurMapper mapper;

    @Override
    public UtilisateurResponseDto getById(Long id) {

        Utilisateur utilisateur =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Utilisateur introuvable"));

        return mapper.toDto(utilisateur);
    }

    @Override
    public List<UtilisateurResponseDto> getAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Création d'un nouvel utilisateur.
     *
     * @return utilisateur créé
     */
    @Transactional
    public UtilisateurResponseDto create() {
        return create(null);
    }

    /**
     * Création d'un nouvel utilisateur.
     *
     * @param requestDto données utilisateur
     * @return utilisateur créé
     */
    @Override
    @Transactional
    public UtilisateurResponseDto create(
            UtilisateurRequestDto requestDto) {

        // Vérifie si le nom d'utilisateur existe déjà
        if (repository.existsByUsername(
                requestDto.getUsername())) {

            throw new BusinessException(
                    "Ce nom d'utilisateur existe déjà");
        }

        // Vérifie si l'adresse email existe déjà
        if (repository.existsByEmail(
                requestDto.getEmail())) {

            throw new BusinessException(
                    "Cet email existe déjà");
        }

        // Recherche du rôle par défaut ROLE_USER
        Role roleUser = roleRepository
                .findByName("ROLE_USER")

                // Exception si le rôle n'existe pas
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "ROLE_USER introuvable"));

        // Construction de l'entité utilisateur
        Utilisateur utilisateur =
                Utilisateur.builder()

                        // Nom d'utilisateur
                        .username(
                                requestDto.getUsername())

                        // Adresse email
                        .email(
                                requestDto.getEmail())

                        // Mot de passe encodé
                        .password(
                                passwordEncoder.encode(
                                        requestDto.getPassword()))

                        // Compte activé par défaut
                        .enabled(true)

                        .build();

        // Attribution du rôle ROLE_USER
        utilisateur.getRoles().add(roleUser);

        // Sauvegarde de l'utilisateur
        Utilisateur savedUser =
                repository.save(utilisateur);

        // Conversion Entité -> DTO
        return mapper.toDto(savedUser);
    }

    @Override
    public void delete(Long id) {

        if (!repository.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Utilisateur introuvable");
        }

        repository.deleteById(id);
    }

    @Override
    public void enable(Long id) {

        Utilisateur utilisateur =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Utilisateur introuvable"));

        utilisateur.setEnabled(true);

        repository.save(utilisateur);
    }

    @Override
    public void disable(Long id) {

        Utilisateur utilisateur =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Utilisateur introuvable"));

        utilisateur.setEnabled(false);

        repository.save(utilisateur);
    }
}