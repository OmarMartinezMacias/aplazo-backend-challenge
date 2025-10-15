package com.aplazo.backend.challenge.service;

import com.aplazo.backend.challenge.Model.Client;
import com.aplazo.backend.challenge.dto.PurchaseCreateDto;
import com.aplazo.backend.challenge.dto.PurchaseResponseDto;
import com.aplazo.backend.challenge.exception.BadRequestException;
import com.aplazo.backend.challenge.repository.ClientRepository;
import com.aplazo.backend.challenge.repository.PurchaseRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PurchaseServiceTest {

    @Mock
    private ClientRepository clientRepo;

    @Mock
    private PurchaseRepository purchaseRepo;

    @InjectMocks
    private PurchaseService purchaseService;

    private PurchaseCreateDto validDto;
    private Client validClient;

    @BeforeEach
    void setUp() {
        validDto = new PurchaseCreateDto();
        validDto.setIdClient(1L);
        validDto.setAmountPurchase(1000.0);

        validClient = Client.builder()
                .id(1L)
                .name("Eren Jaeger")
                .creditAvailable(BigDecimal.valueOf(5000))
                .build();
    }

    @Test
    void testRegisterPurchaseSuccess() {
        when(clientRepo.findById(1L)).thenReturn(Optional.of(validClient));

        PurchaseResponseDto response = purchaseService.registerPurchase(validDto);

        assertNotNull(response);
        assertEquals(1L, response.getClientId());
        assertEquals(BigDecimal.valueOf(1000.0), response.getPrincipal());
        verify(purchaseRepo, times(1)).save(any());
        verify(clientRepo, times(1)).save(any());
    }

    @Test
    void testRegisterPurchaseClientNotFound() {
        when(clientRepo.findById(1L)).thenReturn(Optional.empty());

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            purchaseService.registerPurchase(validDto);
        });

        assertEquals("Client not found", ex.getMessage());
        verify(purchaseRepo, never()).save(any());
    }

    @Test
    void testRegisterPurchaseAmountZero() {
        validDto.setAmountPurchase(0.0);
        when(clientRepo.findById(1L)).thenReturn(Optional.of(validClient));

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            purchaseService.registerPurchase(validDto);
        });

        assertEquals("Purchase amount must be positive", ex.getMessage());
        verify(purchaseRepo, never()).save(any());
    }

    @Test
    void testRegisterPurchaseAmountExceedsCredit() {
        validDto.setAmountPurchase(6000.0);
        when(clientRepo.findById(1L)).thenReturn(Optional.of(validClient));

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            purchaseService.registerPurchase(validDto);
        });

        assertEquals("Purchase amount exceeds available credit", ex.getMessage());
        verify(purchaseRepo, never()).save(any());
    }
}