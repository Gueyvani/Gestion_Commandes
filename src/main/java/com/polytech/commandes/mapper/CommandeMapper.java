package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.response.CommandeResponseDto;
import com.polytech.commandes.dto.response.LigneCommandeResponseDto;
import com.polytech.commandes.entity.Commande;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CommandeMapper {

    private final LigneCommandeMapper ligneCommandeMapper;

    public CommandeResponseDto toDto(
            Commande commande) {

        List<LigneCommandeResponseDto> lignes =
                commande.getLignes()
                        .stream()
                        .map(ligne -> ligneCommandeMapper.toDto(ligne))
                        .toList();
        BigDecimal total =
                lignes.stream()
                        .map(LigneCommandeResponseDto::getMontant)
                        .reduce(
                                BigDecimal.ZERO,
                                BigDecimal::add
                        );

        return CommandeResponseDto.builder()
                .id(commande.getId())
                .dateCommande(
                        commande.getDateCommande()
                )
                .status(
                        commande.getStatus()
                )
                .clientId(
                        commande.getClient().getId()
                )
                .clientNom(
                        commande.getClient().getNom()
                )
                .lignes(lignes)
                .total(total)
                .createdAt(
                        commande.getCreatedAt()
                )
                .updatedAt(
                        commande.getUpdatedAt()
                )
                .createdBy(
                        commande.getCreatedBy()
                )
                .build();
    }
}