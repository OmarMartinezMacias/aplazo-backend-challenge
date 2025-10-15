package com.aplazo.backend.challenge.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientResponseDto {
    private Long idClient;
    private double assignedCreditAmount;
}