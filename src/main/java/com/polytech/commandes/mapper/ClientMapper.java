package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.request.ClientRequestDto;
import com.polytech.commandes.dto.response.ClientResponseDto;
import com.polytech.commandes.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequestDto dto) {

        if (dto == null) {
            return null;
        }

        return Client.builder()
                .nom(dto.getNom())
                .email(dto.getEmail())
                .build();
    }

    public ClientResponseDto toDto(Client client) {

        if (client == null) {
            return null;
        }

        return ClientResponseDto.builder()
                .id(client.getId())
                .nom(client.getNom())
                .email(client.getEmail())
                .build();
    }
}