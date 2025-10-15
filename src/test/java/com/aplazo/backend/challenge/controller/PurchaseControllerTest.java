package com.aplazo.backend.challenge.controller;

import com.aplazo.backend.challenge.dto.PurchaseCreateDto;
import com.aplazo.backend.challenge.dto.PurchaseResponseDto;
import com.aplazo.backend.challenge.service.PurchaseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PurchaseControllerTest {
    @Mock
    private PurchaseService purchaseService;

    @InjectMocks
    private PurchaseController purchaseController;

    @Test
    void testCreatePurchase() {
        PurchaseCreateDto createDto = new PurchaseCreateDto();
        PurchaseResponseDto responseDto = new PurchaseResponseDto();
        when(purchaseService.registerPurchase(createDto)).thenReturn(responseDto);

        ResponseEntity<PurchaseResponseDto> response = purchaseController.createPurchase(createDto);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(responseDto, response.getBody());
        verify(purchaseService, times(1)).registerPurchase(createDto);
    }
}
