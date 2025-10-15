package com.aplazo.backend.challenge.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseResponseDto {
    private Long idPurchase;
    private Long clientId;
    private LocalDate purchaseDate;
    private BigDecimal principal;
    private BigDecimal commission;
    private BigDecimal totalAmount;
    private String scheme;
    private int numberOfPayments;
    private BigDecimal installmentAmount;
    private List<InstallmentInfo> installments;

    @Data
    @AllArgsConstructor
    public static class InstallmentInfo {
        private int number;
        private LocalDate dueDate;
        private BigDecimal amount;
    }
}