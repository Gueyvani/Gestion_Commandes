package com.polytech.commandes.controller;

import com.polytech.commandes.dto.request.UtilisateurRequestDto;
import com.polytech.commandes.dto.response.UtilisateurResponseDto;
import com.polytech.commandes.service.UtilisateurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Gestion des utilisateurs",
        description = "API de gestion des utilisateurs"
)
/**
 * Contrôleur REST permettant la gestion
 * des utilisateurs de l'application.
 */
@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    /**
     * Service métier des utilisateurs.
     */
    private final UtilisateurService service;

    /**
     * Récupérer tous les utilisateurs.
     *
     * GET /api/utilisateurs
     *
     * @return liste des utilisateurs
     */

    /**
     * Endpoint permettant de créer
     * un nouvel utilisateur.
     *
     * @param requestDto données utilisateur
     * @return utilisateur créé
     */
    @PostMapping
    public ResponseEntity<UtilisateurResponseDto> create(
            @RequestBody @Valid
            UtilisateurRequestDto requestDto) {

        return ResponseEntity.ok(
                service.create(requestDto)
        );
    }

    @GetMapping
    public List<UtilisateurResponseDto> getAll() {

        return service.getAll();
    }

    /**
     * Récupérer un utilisateur par son identifiant.
     *
     * GET /api/utilisateurs/{id}
     *
     * @param id identifiant utilisateur
     * @return utilisateur trouvé
     */
    @GetMapping("/{id}")
    public UtilisateurResponseDto getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    /**
     * Activer un utilisateur.
     *
     * PUT /api/utilisateurs/{id}/enable
     *
     * @param id identifiant utilisateur
     * @return message de confirmation
     */
    @PutMapping("/{id}/enable")
    public String enable(
            @PathVariable Long id) {

        service.enable(id);

        return "Utilisateur activé";
    }

    /**
     * Désactiver un utilisateur.
     *
     * PUT /api/utilisateurs/{id}/disable
     *
     * @param id identifiant utilisateur
     * @return message de confirmation
     */
    @PutMapping("/{id}/disable")
    public String disable(
            @PathVariable Long id) {

        service.disable(id);

        return "Utilisateur désactivé";
    }

    /**
     * Supprimer un utilisateur.
     *
     * DELETE /api/utilisateurs/{id}
     *
     * @param id identifiant utilisateur
     * @return message de confirmation
     */
    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id) {

        service.delete(id);

        return "Utilisateur supprimé";
    }
}