package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.ProduitRequestDto;
import com.polytech.commandes.dto.response.ProduitResponseDto;
import com.polytech.commandes.entity.Produit;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.repository.ProduitRepository;
import com.polytech.commandes.service.ProduitService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;

    /**
     * Création d'un produit.
     */
    @Override
    public ProduitResponseDto create(ProduitRequestDto dto) {

        if (produitRepository.existsByNom(dto.getNom())) {
            throw new BusinessException(
                    "Un produit avec ce nom existe déjà"
            );
        }

        Produit produit = Produit.builder()
                .nom(dto.getNom())
                .prix(dto.getPrix())
                .stock(dto.getStock())
                .build();

        return mapToDto(
                produitRepository.save(produit)
        );
    }

    /**
     * Modification d'un produit.
     */
    @Override
    public ProduitResponseDto update(Long id,
                                     ProduitRequestDto dto) {

        Produit produit = produitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Produit introuvable avec l'id : " + id
                        ));

        produit.setNom(dto.getNom());
        produit.setPrix(dto.getPrix());
        produit.setStock(dto.getStock());

        return mapToDto(
                produitRepository.save(produit)
        );
    }

    /**
     * Recherche par identifiant.
     */
    @Override
    public ProduitResponseDto getById(Long id) {

        Produit produit = produitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Produit introuvable avec l'id : " + id
                        ));

        return mapToDto(produit);
    }

    /**
     * Liste paginée des produits.
     */
    @Override
    public Page<ProduitResponseDto> getAll(
            int page,
            int size,
            String sort) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sort)
        );

        return produitRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    /**
     * Suppression d'un produit.
     */
    @Override
    public void delete(Long id) {

        Produit produit = produitRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Produit introuvable avec l'id : " + id
                        ));

        produitRepository.delete(produit);
    }

    /**
     * Recherche multicritère.
     */
    @Override
    public Page<ProduitResponseDto> rechercher(
            Double minPrix,
            Double maxPrix,
            Integer stockMin,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        return produitRepository.rechercherProduits(
                        minPrix != null ? BigDecimal.valueOf(minPrix) : null,
                        maxPrix != null ? BigDecimal.valueOf(maxPrix) : null,
                        stockMin,
                        pageable
                )
                .map(this::mapToDto);
    }

    /**
     * Conversion Entité -> DTO.
     */
    private ProduitResponseDto mapToDto(Produit produit) {

        return ProduitResponseDto.builder()
                .id(produit.getId())
                .nom(produit.getNom())
                .prix(produit.getPrix())
                .stock(produit.getStock())
                .createur(
                        produit.getCreateur() != null
                                ? produit.getCreateur().getUsername()
                                : null
                )
                .build();
    }
}