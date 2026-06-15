package com.polytech.commandes.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientResponseDto {

    private Long id;

    private String nom;

    private String email;

    private Long utilisateurId;

    private String username;
}