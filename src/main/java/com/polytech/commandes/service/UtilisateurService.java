package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.UtilisateurRequestDto;
import com.polytech.commandes.dto.response.UtilisateurResponseDto;

import java.util.List;

/**
 * Interface définissant les opérations
 * métier liées aux utilisateurs.
 */
public interface UtilisateurService {

    /**
     * Rechercher un utilisateur par son ID.
     *
     * @param id identifiant utilisateur
     * @return utilisateur trouvé
     */
    UtilisateurResponseDto getById(Long id);

    /**
     * Récupérer tous les utilisateurs.
     *
     * @return liste des utilisateurs
     */
    List<UtilisateurResponseDto> getAll();

    /**
     * Supprimer un utilisateur.
     *
     * @param id identifiant utilisateur
     */
    void delete(Long id);

    /**
     * Activer un utilisateur.
     *
     * @param id identifiant utilisateur
     */
    void enable(Long id);

    /**
     * Désactiver un utilisateur.
     *
     * @param id identifiant utilisateur
     */
    void disable(Long id);

    UtilisateurResponseDto create(
            UtilisateurRequestDto requestDto);
}