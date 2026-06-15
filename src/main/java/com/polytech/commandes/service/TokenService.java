package com.polytech.commandes.service;

import com.polytech.commandes.dto.response.TokenResponseDto;

import java.util.List;

public interface TokenService {

    TokenResponseDto getById(Long id);

    TokenResponseDto getByToken(String token);

    List<TokenResponseDto> getAll();

    List<TokenResponseDto> getByUtilisateur(Long utilisateurId);

    void revoke(Long id);

    void delete(Long id);
}