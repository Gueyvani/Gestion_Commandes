package com.polytech.commandes.dto.response;

import com.polytech.commandes.enums.CommandeStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommandeResponseDto {

    private Long id;

    private LocalDateTime dateCommande;

    private CommandeStatus status;

    private Long clientId;

    private String clientNom;

    private List<LigneCommandeResponseDto> lignes;

    private BigDecimal total;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String createdBy;
}