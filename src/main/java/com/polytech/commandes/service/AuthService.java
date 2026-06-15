package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.LoginRequestDto;
import com.polytech.commandes.dto.request.RegisterRequestDto;
import com.polytech.commandes.dto.response.AuthResponseDto;

public interface AuthService {

    /**
     * Inscription utilisateur.
     */
    AuthResponseDto register(
            RegisterRequestDto request
    );

    /**
     * Authentification utilisateur.
     */
    AuthResponseDto login(
            LoginRequestDto request
    );

    /**
     * Déconnexion utilisateur.
     */
    void logout(String token);
}