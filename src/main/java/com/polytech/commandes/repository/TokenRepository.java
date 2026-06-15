package com.polytech.commandes.repository;

import com.polytech.commandes.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repository de gestion des tokens.
 */
public interface TokenRepository
        extends JpaRepository<Token, Long> {

    /**
     * Rechercher un token par sa valeur.
     */
    Optional<Token> findByToken(String token);

    /**
     * Récupérer tous les tokens
     * d'un utilisateur.
     */
    List<Token> findByUtilisateurId(Long utilisateurId);

    /**
     * Récupérer tous les tokens actifs.
     */
    List<Token> findByRevokedFalse();
}