package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.ClientRequestDto;
import com.polytech.commandes.dto.response.ClientResponseDto;

import java.util.List;

public interface ClientService {

    /**
     * Créer un client.
     */
    ClientResponseDto create(ClientRequestDto dto);

    /**
     * Modifier un client.
     */
    ClientResponseDto update(Long id, ClientRequestDto dto);

    /**
     * Rechercher un client par son id.
     */
    ClientResponseDto getById(Long id);

    /**
     * Retourner tous les clients.
     */
    List<ClientResponseDto> getAll();

    /**
     * Supprimer un client.
     */
    void delete(Long id);
}