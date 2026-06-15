package com.polytech.commandes.service;

import com.polytech.commandes.dto.response.LigneCommandeResponseDto;

import java.util.List;

public interface LigneCommandeService {

    LigneCommandeResponseDto getById(Long id);

    List<LigneCommandeResponseDto> getByCommande(Long commandeId);

    void delete(Long id);
}