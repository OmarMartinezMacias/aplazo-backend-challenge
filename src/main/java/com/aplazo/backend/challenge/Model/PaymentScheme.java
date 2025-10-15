package com.aplazo.backend.challenge.Model;

import lombok.*;
import java.math.BigDecimal;
import java.time.Period;

@Data
@AllArgsConstructor
public class PaymentScheme {
    private String name;
    private int numberOfPayments;
    private Period frequency;
    private BigDecimal interestRate;

    public static PaymentScheme scheme1() {
        return new PaymentScheme("Scheme 1", 5, Period.ofDays(14), BigDecimal.valueOf(0.13));
    }

    public static PaymentScheme scheme2() {
        return new PaymentScheme("Scheme 2", 5, Period.ofDays(14), BigDecimal.valueOf(0.16));
    }
}