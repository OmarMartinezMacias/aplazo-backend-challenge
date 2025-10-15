package com.aplazo.backend.challenge.controller;

import com.aplazo.backend.challenge.Model.Purchase;
import com.aplazo.backend.challenge.dto.PurchaseCreateDto;
import com.aplazo.backend.challenge.dto.PurchaseResponseDto;
import com.aplazo.backend.challenge.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/")
@RequiredArgsConstructor
public class PurchaseController {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);
    private final PurchaseService purchaseService;

    @PostMapping("purchases")
    public ResponseEntity<PurchaseResponseDto> createPurchase(@RequestBody PurchaseCreateDto purchaseCreateDto) {
        logger.info("Incoming request for client id: {}", purchaseCreateDto.getIdClient());
        PurchaseResponseDto response = purchaseService.registerPurchase(purchaseCreateDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("findAllPurchases")
    public ResponseEntity<List<Purchase>> findAllPurchases() {
        return ResponseEntity.ok().body(purchaseService.findAllPurchases());
    }

}