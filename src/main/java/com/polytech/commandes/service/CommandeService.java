package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.CommandeRequestDto;
import com.polytech.commandes.dto.response.CommandeResponseDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface CommandeService {

    /**
     * Créer une commande.
     */
    CommandeResponseDto creerCommande(
            CommandeRequestDto dto
    );

    /**
     * Valider une commande.
     */
    CommandeResponseDto validerCommande(
            Long commandeId
    );

    /**
     * Annuler une commande.
     */
    CommandeResponseDto annulerCommande(
            Long commandeId
    );

    /**
     * Rechercher une commande par id.
     */
    CommandeResponseDto getById(Long id);

    /**
     * Retourner toutes les commandes.
     */
    List<CommandeResponseDto> getAll();

    /**
     * Retourner les commandes d'un client.
     */
    List<CommandeResponseDto> getCommandesClient(
            Long clientId
    );

    /**
     * Retourner les commandes entre deux dates.
     */
    List<CommandeResponseDto> getEntreDates(
            LocalDateTime debut,
            LocalDateTime fin
    );

    /**
     * Calcul du chiffre d'affaires.
     */
    BigDecimal chiffreAffaires();

    /**
     * Supprimer une commande.
     */
    void delete(Long id);
}