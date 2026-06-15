package com.polytech.commandes.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

/**
 * DTO utilisé pour la création ou la modification
 * d'un token.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenRequestDto {

    /**
     * Valeur du token JWT.
     */
    @NotBlank(message = "Le token est obligatoire")
    private String token;

    /**
     * Date d'expiration du token.
     */
    @NotNull(message = "La date d'expiration est obligatoire")
    private Date expiredDate;

    /**
     * Indique si le token est révoqué.
     */
    private Boolean revoked;

    /**
     * Identifiant de l'utilisateur propriétaire du token.
     */
    @NotNull(message = "L'identifiant de l'utilisateur est obligatoire")
    private Long utilisateurId;
}