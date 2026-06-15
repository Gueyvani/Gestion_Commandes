package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.response.UtilisateurResponseDto;
import com.polytech.commandes.entity.Utilisateur;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper permettant la conversion
 * Entité -> DTO.
 */
@Component
public class UtilisateurMapper {

    /**
     * Convertir un utilisateur en DTO.
     *
     * @param utilisateur entité utilisateur
     * @return DTO utilisateur
     */
    public UtilisateurResponseDto toDto(
            Utilisateur utilisateur) {

        return UtilisateurResponseDto.builder()
                .id(utilisateur.getId())
                .username(utilisateur.getUsername())
                .email(utilisateur.getEmail())
                .enabled(utilisateur.getEnabled())
                .roles(
                        utilisateur.getRoles()
                                .stream()
                                .map(role -> role.getName())
                                .collect(Collectors.toSet())
                )
                .build();
    }
}