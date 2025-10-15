package com.aplazo.backend.challenge.service;

import com.aplazo.backend.challenge.Model.Client;
import com.aplazo.backend.challenge.Model.Installment;
import com.aplazo.backend.challenge.Model.PaymentScheme;
import com.aplazo.backend.challenge.Model.Purchase;
import com.aplazo.backend.challenge.controller.ClientController;
import com.aplazo.backend.challenge.dto.PurchaseCreateDto;
import com.aplazo.backend.challenge.dto.PurchaseResponseDto;
import com.aplazo.backend.challenge.exception.BadRequestException;
import com.aplazo.backend.challenge.repository.ClientRepository;
import com.aplazo.backend.challenge.repository.PurchaseRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PurchaseService {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);

    private final ClientRepository clientRepo;
    private final PurchaseRepository purchaseRepo;

    public PurchaseResponseDto registerPurchase(PurchaseCreateDto purchaseCreateDto) {
        logger.info("Creating new purchase order");
        Client client = clientRepo.findById(purchaseCreateDto.getIdClient())
                .orElseThrow(() -> new BadRequestException("Client not found"));

        BigDecimal amount = BigDecimal.valueOf(purchaseCreateDto.getAmountPurchase());
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Purchase amount must be positive");
        }
        if (amount.compareTo(client.getCreditAvailable()) > 0) {
            throw new BadRequestException("Purchase amount exceeds available credit");
        }

        PaymentScheme scheme = chooseScheme(client);

        BigDecimal commission = amount.multiply(scheme.getInterestRate()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = amount.add(commission).setScale(2, RoundingMode.HALF_UP);
        int n = scheme.getNumberOfPayments();
        BigDecimal installment = total.divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);

        LocalDate purchaseDate = LocalDate.now();
        List<Installment> installments = new ArrayList<>();
        List<PurchaseResponseDto.InstallmentInfo> responseInstallments = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            LocalDate due = purchaseDate.plusDays(14L * i);
            Installment inst = Installment.builder()
                    .number(i + 1)
                    .dueDate(due)
                    .amount(installment)
                    .paid(false)
                    .build();
            installments.add(inst);
            responseInstallments.add(
                    new PurchaseResponseDto.InstallmentInfo(i + 1, due, installment)
            );
        }

        Purchase purchase = Purchase.builder()
                .client(client)
                .principal(amount)
                .commission(commission)
                .totalAmount(total)
                .numberOfPayments(n)
                .schemeName(scheme.getName())
                .installmentAmount(installment)
                .purchaseDate(purchaseDate)
                .installments(installments)
                .build();

        installments.forEach(i -> i.setPurchase(purchase));

        purchaseRepo.save(purchase);

        client.setCreditAvailable(client.getCreditAvailable().subtract(amount));
        clientRepo.save(client);

        return PurchaseResponseDto.builder()
                .idPurchase(purchase.getId())
                .clientId(client.getId())
                .purchaseDate(purchaseDate)
                .principal(amount)
                .commission(commission)
                .totalAmount(total)
                .scheme(scheme.getName())
                .numberOfPayments(n)
                .installmentAmount(installment)
                .installments(responseInstallments)
                .build();
    }

    private PaymentScheme chooseScheme(Client client) {
        String firstName = client.getName().split("\\s+")[0];
        char initial = Character.toUpperCase(firstName.charAt(0));
        if (initial == 'C' || initial == 'L' || initial == 'H') {
            return PaymentScheme.scheme1();
        } else if (client.getId() > 25) {
            return PaymentScheme.scheme2();
        } else {
            return PaymentScheme.scheme2();
        }
    }

    public List<Purchase> findAllPurchases() {
        return purchaseRepo.findAll();
    }
}
