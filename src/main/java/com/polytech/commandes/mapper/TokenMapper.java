package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.response.TokenResponseDto;
import com.polytech.commandes.entity.Token;
import org.springframework.stereotype.Component;

/**
 * Mapper Token -> DTO.
 */
@Component
public class TokenMapper {

    public TokenResponseDto toDto(Token token) {

        return TokenResponseDto.builder()
                .id(token.getId())
                .token(token.getToken())
                .expiredDate(token.getExpiredDate())
                .revoked(token.getRevoked())
                .utilisateurId(
                        token.getUtilisateur().getId()
                )
                .username(
                        token.getUtilisateur().getUsername()
                )
                .build();
    }
}