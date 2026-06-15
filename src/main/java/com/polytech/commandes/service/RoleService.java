package com.polytech.commandes.service;

import com.polytech.commandes.dto.request.RoleRequestDto;
import com.polytech.commandes.dto.response.RoleResponseDto;

import java.util.List;

public interface RoleService {

    RoleResponseDto create(RoleRequestDto dto);

    RoleResponseDto update(Long id, RoleRequestDto dto);

    RoleResponseDto getById(Long id);

    List<RoleResponseDto> getAll();

    void delete(Long id);
}