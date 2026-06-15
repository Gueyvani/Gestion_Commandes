package com.polytech.commandes.dto.response;

import lombok.*;

import java.util.Date;

/**
 * DTO retourné lors de la consultation
 * d'un token.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenResponseDto {

    private Long id;

    private String token;

    private Date expiredDate;

    private Boolean revoked;

    private Long utilisateurId;

    private String username;
}