package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.ProduitRequestDto;
import com.polytech.commandes.dto.response.ProduitResponseDto;
import org.springframework.data.domain.Page;

public interface ProduitService {

    /**
     * Créer un produit.
     */
    ProduitResponseDto create(ProduitRequestDto dto);

    /**
     * Modifier un produit.
     */
    ProduitResponseDto update(Long id, ProduitRequestDto dto);

    /**
     * Rechercher un produit par son identifiant.
     */
    ProduitResponseDto getById(Long id);

    /**
     * Retourner tous les produits avec pagination.
     */
    Page<ProduitResponseDto> getAll(
            int page,
            int size,
            String sort
    );

    /**
     * Supprimer un produit.
     */
    void delete(Long id);

    /**
     * Recherche multicritère.
     */
    Page<ProduitResponseDto> rechercher(
            Double minPrix,
            Double maxPrix,
            Integer stockMin,
            int page,
            int size
    );
}