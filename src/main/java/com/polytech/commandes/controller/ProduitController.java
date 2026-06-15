package com.polytech.commandes.controller;

import com.polytech.commandes.dto.request.ProduitRequestDto;
import com.polytech.commandes.dto.response.ProduitResponseDto;
import com.polytech.commandes.service.ProduitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @PostMapping
    public ProduitResponseDto create(
            @Valid @RequestBody ProduitRequestDto dto) {

        return produitService.create(dto);
    }

    @PutMapping("/{id}")
    public ProduitResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody ProduitRequestDto dto) {

        return produitService.update(id, dto);
    }

    @GetMapping("/{id}")
    public ProduitResponseDto getById(
            @PathVariable Long id) {

        return produitService.getById(id);
    }

    @GetMapping
    public Page<ProduitResponseDto> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {

        return produitService.getAll(page, size, sort);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        produitService.delete(id);
    }
}