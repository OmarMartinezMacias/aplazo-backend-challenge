package com.aplazo.backend.challenge.service;

import com.aplazo.backend.challenge.Model.Client;
import com.aplazo.backend.challenge.dto.ClientCreateDto;
import com.aplazo.backend.challenge.dto.ClientResponseDto;
import com.aplazo.backend.challenge.exception.BadRequestException;
import com.aplazo.backend.challenge.repository.ClientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientService clientService;

    private ClientCreateDto validDto;

    @BeforeEach
    void setUp() {
        validDto = new ClientCreateDto();
        validDto.setName("Tanjiro Kamado");
        validDto.setBirthDate("1995/05/20");
    }

    @Test
    void testCreateClientSuccess() {
        ClientResponseDto response = clientService.createClient(validDto);

        assertNotNull(response);
        assertEquals(5000.0, response.getAssignedCreditAmount());

        ArgumentCaptor<Client> captor = ArgumentCaptor.forClass(Client.class);
        verify(clientRepository).save(captor.capture());
        assertEquals("Tanjiro Kamado", captor.getValue().getName());
    }

    @Test
    void testCreateClientWithInvalidDateFormat() {
        validDto.setBirthDate("20-05-1995");

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            clientService.createClient(validDto);
        });

        assertEquals("Invalid date format (expected YYYY/MM/DD)", ex.getMessage());
        verify(clientRepository, never()).save(any());
    }

    @Test
    void testCreateClientWithUnderage() {
        validDto.setBirthDate(LocalDate.now().minusYears(17).toString().replace("-", "/"));

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            clientService.createClient(validDto);
        });

        assertEquals("Client not accepted (must be 18–65)", ex.getMessage());
        verify(clientRepository, never()).save(any());
    }

    @Test
    void testCreateClientWithOverage() {
        validDto.setBirthDate(LocalDate.now().minusYears(70).toString().replace("-", "/"));

        BadRequestException ex = assertThrows(BadRequestException.class, () -> {
            clientService.createClient(validDto);
        });

        assertEquals("Client not accepted (must be 18–65)", ex.getMessage());
        verify(clientRepository, never()).save(any());
    }
}