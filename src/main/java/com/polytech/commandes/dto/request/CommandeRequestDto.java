package com.polytech.commandes.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommandeRequestDto {

    @NotNull
    private Long clientId;

    private List<LigneCommandeRequestDto> lignes;
}