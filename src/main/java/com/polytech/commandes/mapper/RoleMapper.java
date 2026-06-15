package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.request.RoleRequestDto;
import com.polytech.commandes.dto.response.RoleResponseDto;
import com.polytech.commandes.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public Role toEntity(RoleRequestDto dto) {

        return Role.builder()
                .name(dto.getName())
                .build();
    }

    public RoleResponseDto toDto(Role role) {

        return RoleResponseDto.builder()
                .id(role.getId())
                .name(role.getName())
                .build();
    }
}