package com.polytech.commandes.controller;

import com.polytech.commandes.dto.request.RoleRequestDto;
import com.polytech.commandes.dto.response.RoleResponseDto;
import com.polytech.commandes.service.RoleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public RoleResponseDto create(
            @Valid @RequestBody RoleRequestDto dto) {

        return roleService.create(dto);
    }

    @PutMapping("/{id}")
    public RoleResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody RoleRequestDto dto) {

        return roleService.update(id, dto);
    }

    @GetMapping("/{id}")
    public RoleResponseDto getById(
            @PathVariable Long id) {

        return roleService.getById(id);
    }

    @GetMapping
    public List<RoleResponseDto> getAll() {

        return roleService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id) {

        roleService.delete(id);
    }
}