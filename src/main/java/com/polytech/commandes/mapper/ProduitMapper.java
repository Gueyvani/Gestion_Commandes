package com.polytech.commandes.mapper;

import com.polytech.commandes.dto.request.ProduitRequestDto;
import com.polytech.commandes.dto.response.ProduitResponseDto;
import com.polytech.commandes.entity.Produit;
import org.springframework.stereotype.Component;

@Component
public class ProduitMapper {

    public Produit toEntity(ProduitRequestDto dto) {

        if (dto == null) {
            return null;
        }

        return Produit.builder()
                .nom(dto.getNom())
                .prix(dto.getPrix())
                .stock(dto.getStock())
                .build();
    }

    public ProduitResponseDto toDto(Produit produit) {

        if (produit == null) {
            return null;
        }

        return ProduitResponseDto.builder()
                .id(produit.getId())
                .nom(produit.getNom())
                .prix(produit.getPrix())
                .stock(produit.getStock())
                .build();
    }
}