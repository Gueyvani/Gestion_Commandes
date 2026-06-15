package com.polytech.commandes.controller;

import com.polytech.commandes.dto.response.TokenResponseDto;
import com.polytech.commandes.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST de gestion des tokens.
 */
@RestController
@RequestMapping("/api/tokens")
@RequiredArgsConstructor
public class TokenController {

    private final TokenService tokenService;

    /**
     * Liste de tous les tokens.
     */
    @GetMapping
    public List<TokenResponseDto> getAll() {

        return tokenService.getAll();
    }

    /**
     * Rechercher un token par son id.
     */
    @GetMapping("/{id}")
    public TokenResponseDto getById(
            @PathVariable Long id) {

        return tokenService.getById(id);
    }

    /**
     * Rechercher un token par sa valeur.
     */
    @GetMapping("/search")
    public TokenResponseDto getByToken(
            @RequestParam String token) {

        return tokenService.getByToken(token);
    }

    /**
     * Liste des tokens d'un utilisateur.
     */
    @GetMapping("/utilisateur/{utilisateurId}")
    public List<TokenResponseDto> getByUtilisateur(
            @PathVariable Long utilisateurId) {

        return tokenService.getByUtilisateur(
                utilisateurId);
    }

    /**
     * Révoquer un token.
     */
    @PutMapping("/{id}/revoke")
    public String revoke(
            @PathVariable Long id) {

        tokenService.revoke(id);

        return "Token révoqué avec succès";
    }

    /**
     * Supprimer un token.
     */
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id) {

        tokenService.delete(id);

        return "Token supprimé avec succès";
    }
}