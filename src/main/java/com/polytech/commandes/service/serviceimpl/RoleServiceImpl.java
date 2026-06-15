package com.polytech.commandes.service.serviceimpl;

import com.polytech.commandes.dto.request.RoleRequestDto;
import com.polytech.commandes.dto.response.RoleResponseDto;
import com.polytech.commandes.entity.Role;
import com.polytech.commandes.exception.BusinessException;
import com.polytech.commandes.exception.ResourceNotFoundException;
import com.polytech.commandes.mapper.RoleMapper;
import com.polytech.commandes.repository.RoleRepository;
import com.polytech.commandes.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponseDto create(RoleRequestDto dto) {

        if (roleRepository.existsByName(dto.getName())) {
            throw new BusinessException(
                    "Ce rôle existe déjà");
        }

        Role role = roleMapper.toEntity(dto);

        return roleMapper.toDto(
                roleRepository.save(role)
        );
    }

    @Override
    public RoleResponseDto update(
            Long id,
            RoleRequestDto dto) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rôle introuvable"));

        role.setName(dto.getName());

        return roleMapper.toDto(
                roleRepository.save(role)
        );
    }

    @Override
    public RoleResponseDto getById(Long id) {

        return roleMapper.toDto(
                roleRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Rôle introuvable"))
        );
    }

    @Override
    public List<RoleResponseDto> getAll() {

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toDto)
                .toList();
    }

    @Override
    public void delete(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rôle introuvable"));

        roleRepository.delete(role);
    }
}