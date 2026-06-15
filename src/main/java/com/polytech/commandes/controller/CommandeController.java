package com.polytech.commandes.controller;

import com.polytech.commandes.dto.request.CommandeRequestDto;
import com.polytech.commandes.dto.response.CommandeResponseDto;
import com.polytech.commandes.service.CommandeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/commandes")
@RequiredArgsConstructor
public class CommandeController {

    private final CommandeService commandeService;

    @PostMapping
    public CommandeResponseDto creerCommande(
            @RequestBody CommandeRequestDto dto) {

        return commandeService.creerCommande(dto);
    }

    @PutMapping("/{id}/valider")
    public CommandeResponseDto validerCommande(
            @PathVariable Long id) {

        return commandeService.validerCommande(id);
    }

    @PutMapping("/{id}/annuler")
    public CommandeResponseDto annulerCommande(
            @PathVariable Long id) {

        return commandeService.annulerCommande(id);
    }

    @GetMapping("/{id}")
    public CommandeResponseDto getById(
            @PathVariable Long id) {

        return commandeService.getById(id);
    }

    @GetMapping
    public List<CommandeResponseDto> getAll() {

        return commandeService.getAll();
    }

    @GetMapping("/client/{clientId}")
    public List<CommandeResponseDto> getClientCommandes(
            @PathVariable Long clientId) {

        return commandeService.getCommandesClient(clientId);
    }

    @GetMapping("/periode")
    public List<CommandeResponseDto> getEntreDates(
            @RequestParam LocalDateTime debut,
            @RequestParam LocalDateTime fin) {

        return commandeService.getEntreDates(debut, fin);
    }

    @GetMapping("/chiffre-affaires")
    public BigDecimal chiffreAffaires() {

        return commandeService.chiffreAffaires();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        commandeService.delete(id);
    }
}