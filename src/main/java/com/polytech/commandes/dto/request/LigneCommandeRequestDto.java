package com.polytech.commandes.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LigneCommandeRequestDto {

    @NotNull
    private Long produitId;

    @NotNull
    @Min(1)
    private Integer quantite;
}