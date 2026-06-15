package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.response.LigneCommandeResponseDto;
import com.polytech.commandes.entity.LigneCommande;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class LigneCommandeMapper {

    public LigneCommandeResponseDto toDto(
            LigneCommande ligneCommande) {

        return LigneCommandeResponseDto.builder()
                .id(ligneCommande.getId())
                .produitId(ligneCommande.getProduit().getId())
                .produitNom(ligneCommande.getProduit().getNom())
                .quantite(ligneCommande.getQuantite())
                .prixUnitaire(ligneCommande.getPrixUnitaire())
                .montant(
                        ligneCommande.getPrixUnitaire()
                                .multiply(
                                        BigDecimal.valueOf(
                                                ligneCommande.getQuantite()
                                        )
                                )
                )
                .build();
    }
}