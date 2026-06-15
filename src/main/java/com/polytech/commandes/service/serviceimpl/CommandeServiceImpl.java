package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.CommandeRequestDto;
import com.polytech.commandes.dto.request.LigneCommandeRequestDto;
import com.polytech.commandes.dto.response.CommandeResponseDto;
import com.polytech.commandes.dto.response.LigneCommandeResponseDto;
import com.polytech.commandes.entity.*;
import com.polytech.commandes.enums.CommandeStatus;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.repository.ClientRepository;
import com.polytech.commandes.repository.CommandeRepository;
import com.polytech.commandes.repository.LigneCommandeRepository;
import com.polytech.commandes.repository.ProduitRepository;
import com.polytech.commandes.service.CommandeService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommandeServiceImpl implements CommandeService {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;
    private final ProduitRepository produitRepository;
    private final LigneCommandeRepository ligneCommandeRepository;

    @Override
    public CommandeResponseDto creerCommande(CommandeRequestDto dto) {

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Client introuvable avec l'id : "
                                        + dto.getClientId()));

        Commande commande = Commande.builder()
                .client(client)
                .status(CommandeStatus.CREATED)
                .build();

        commande = commandeRepository.save(commande);

        for (LigneCommandeRequestDto ligneDto : dto.getLignes()) {

            Produit produit = produitRepository.findById(
                            ligneDto.getProduitId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Produit introuvable avec l'id : "
                                            + ligneDto.getProduitId()));

            if (produit.getStock() < ligneDto.getQuantite()) {
                throw new BusinessException(
                        "Stock insuffisant pour le produit : "
                                + produit.getNom());
            }

            LigneCommande ligne = LigneCommande.builder()
                    .commande(commande)
                    .produit(produit)
                    .quantite(ligneDto.getQuantite())
                    .prixUnitaire(produit.getPrix())
                    .build();

            ligneCommandeRepository.save(ligne);

            commande.getLignes().add(ligne);
        }

        return mapToDto(commandeRepository.save(commande));
    }

    @Override
    public CommandeResponseDto validerCommande(Long commandeId) {

        Commande commande = commandeRepository.findById(commandeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Commande introuvable"));

        if (commande.getStatus() == CommandeStatus.VALIDATED) {
            throw new BusinessException(
                    "La commande est déjà validée");
        }

        if (commande.getStatus() == CommandeStatus.CANCELLED) {
            throw new BusinessException(
                    "Impossible de valider une commande annulée");
        }

        for (LigneCommande ligne : commande.getLignes()) {

            Produit produit = ligne.getProduit();

            if (produit.getStock() < ligne.getQuantite()) {
                throw new BusinessException(
                        "Stock insuffisant pour : "
                                + produit.getNom());
            }

            produit.setStock(
                    produit.getStock() - ligne.getQuantite()
            );

            produitRepository.save(produit);
        }

        commande.setStatus(CommandeStatus.VALIDATED);

        return mapToDto(
                commandeRepository.save(commande)
        );
    }

    @Override
    public CommandeResponseDto annulerCommande(Long commandeId) {

        Commande commande = commandeRepository.findById(commandeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Commande introuvable"));

        if (commande.getStatus() == CommandeStatus.CANCELLED) {
            throw new BusinessException(
                    "Commande déjà annulée");
        }

        commande.setStatus(CommandeStatus.CANCELLED);

        return mapToDto(
                commandeRepository.save(commande)
        );
    }

    @Override
    public CommandeResponseDto getById(Long id) {

        return mapToDto(
                commandeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Commande introuvable"))
        );
    }

    @Override
    public List<CommandeResponseDto> getAll() {

        return commandeRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<CommandeResponseDto> getCommandesClient(Long clientId) {

        return commandeRepository.findByClientId(clientId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<CommandeResponseDto> getEntreDates(
            LocalDateTime debut,
            LocalDateTime fin) {

        return commandeRepository
                .rechercherEntreDates(debut, fin)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public BigDecimal chiffreAffaires() {

        return commandeRepository.chiffreAffaires(
                CommandeStatus.VALIDATED
        );
    }

    @Override
    public void delete(Long id) {

        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Commande introuvable"));

        commandeRepository.delete(commande);
    }

    /**
     * Mapping Commande -> DTO
     */
    private CommandeResponseDto mapToDto(Commande commande) {

        List<LigneCommandeResponseDto> lignes =
                commande.getLignes()
                        .stream()
                        .map(ligne ->
                                LigneCommandeResponseDto.builder()
                                        .id(ligne.getId())
                                        .produitId(
                                                ligne.getProduit().getId())
                                        .produitNom(
                                                ligne.getProduit().getNom())
                                        .quantite(
                                                ligne.getQuantite())
                                        .prixUnitaire(
                                                ligne.getPrixUnitaire())
                                        .montant(
                                                ligne.getPrixUnitaire()
                                                        .multiply(
                                                                BigDecimal.valueOf(
                                                                        ligne.getQuantite())))
                                        .build())
                        .toList();

        BigDecimal total = lignes.stream()
                .map(LigneCommandeResponseDto::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CommandeResponseDto.builder()
                .id(commande.getId())
                .dateCommande(commande.getDateCommande())
                .status(commande.getStatus())
                .clientId(commande.getClient().getId())
                .clientNom(commande.getClient().getNom())
                .lignes(lignes)
                .total(total)
                .createdAt(commande.getCreatedAt())
                .updatedAt(commande.getUpdatedAt())
                .createdBy(commande.getCreatedBy())
                .build();
    }
}