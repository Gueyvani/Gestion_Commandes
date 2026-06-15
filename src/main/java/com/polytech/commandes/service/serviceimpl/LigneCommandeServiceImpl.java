package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.response.LigneCommandeResponseDto;
import com.polytech.commandes.entity.LigneCommande;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.mapper.LigneCommandeMapper;
import com.polytech.commandes.repository.LigneCommandeRepository;
import com.polytech.commandes.service.LigneCommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation du service de gestion
 * des lignes de commande.
 */
@Service
@RequiredArgsConstructor
public class LigneCommandeServiceImpl
        implements LigneCommandeService {

    /**
     * Repository permettant l'accès
     * aux données des lignes de commande.
     */
    private final LigneCommandeRepository repository;

    /**
     * Mapper utilisé pour convertir
     * les entités en DTO.
     */
    private final LigneCommandeMapper ligneCommandeMapper;

    /**
     * Récupérer une ligne de commande
     * par son identifiant.
     *
     * @param id identifiant de la ligne
     * @return LigneCommandeResponseDto
     */
    @Override
    public LigneCommandeResponseDto getById(Long id) {

        LigneCommande ligne = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Ligne commande introuvable"));

        return ligneCommandeMapper.toDto(ligne);
    }

    /**
     * Récupérer toutes les lignes
     * associées à une commande.
     *
     * @param commandeId identifiant de la commande
     * @return liste des lignes de commande
     */
    @Override
    public List<LigneCommandeResponseDto> getByCommande(
            Long commandeId) {

        return repository.findByCommandeId(commandeId)
                .stream()
                .map(ligneCommandeMapper::toDto)
                .toList();
    }

    /**
     * Supprimer une ligne de commande.
     *
     * @param id identifiant de la ligne
     */
    @Override
    public void delete(Long id) {

        repository.deleteById(id);
    }
}