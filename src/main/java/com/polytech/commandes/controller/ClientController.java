package com.polytech.commandes.controller;

import com.polytech.commandes.dto.request.ClientRequestDto;
import com.polytech.commandes.dto.response.ClientResponseDto;
import com.polytech.commandes.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    public ClientResponseDto create(
            @Valid @RequestBody ClientRequestDto dto) {

        return clientService.create(dto);
    }

    @PutMapping("/{id}")
    public ClientResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody ClientRequestDto dto) {

        return clientService.update(id, dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto getById(
            @PathVariable Long id) {

        return clientService.getById(id);
    }

    @GetMapping
    public List<ClientResponseDto> getAll() {

        return clientService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        clientService.delete(id);
    }
}