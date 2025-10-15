package com.aplazo.backend.challenge.dto;

import lombok.Data;

@Data
public class PurchaseCreateDto {
    private Long idClient;
    private double amountPurchase;
}