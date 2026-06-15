package com.polytech.commandes.dto.response;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UtilisateurResponseDto {

    private Long id;

    private String username;

    private String email;

    private Boolean enabled;

    private Set<String> roles;
}