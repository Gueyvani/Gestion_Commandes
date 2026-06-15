package com.polytech.commandes.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LigneCommandeResponseDto {

    private Long id;

    private Long produitId;

    private String produitNom;

    private Integer quantite;

    private BigDecimal prixUnitaire;

    private BigDecimal montant;
}