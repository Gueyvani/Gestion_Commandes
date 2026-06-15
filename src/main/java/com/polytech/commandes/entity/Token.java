package com.polytech.commandes.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

/**
 * Entité représentant un token JWT enregistré
 * en base de données.
 *
 * Elle permet de gérer les sessions utilisateurs
 * et de révoquer les tokens lors de la déconnexion.
 */
@Entity
@Table(name = "tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Token {

    /**
     * Identifiant unique du token.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Valeur du token JWT.
     *
     * unique = true :
     * empêche l'enregistrement de doublons.
     */
    @Column(
            nullable = false,
            unique = true,
            length = 1000
    )
    private String token;

    /**
     * Date d'expiration du token.
     *
     * Au-delà de cette date,
     * le token n'est plus valide.
     */
    private Date expiredDate;

    /**
     * Indique si le token a été révoqué.
     *
     * false : token actif
     * true  : token invalide
     */
    @Builder.Default
    private Boolean revoked = false;

    /**
     * Utilisateur propriétaire du token.
     *
     * Plusieurs tokens peuvent appartenir
     * au même utilisateur.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;
}