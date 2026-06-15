package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository de gestion des utilisateurs.
 */
public interface UtilisateurRepository
        extends JpaRepository<Utilisateur, Long> {

    /**
     * Recherche un utilisateur par username.
     */
    Optional<Utilisateur> findByUsername(String username);

    /**
     * Recherche un utilisateur par email.
     */
    Optional<Utilisateur> findByEmail(String email);

    /**
     * Vérifie l'existence d'un username.
     */
    boolean existsByUsername(String username);

    /**
     * Vérifie l'existence d'un email.
     */
    boolean existsByEmail(String email);
}