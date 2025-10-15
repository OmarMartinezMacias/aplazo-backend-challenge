package com.aplazo.backend.challenge.controller;

import com.aplazo.backend.challenge.dto.ClientCreateDto;
import com.aplazo.backend.challenge.dto.ClientResponseDto;
import com.aplazo.backend.challenge.service.ClientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class ClientControllerTest {

    @Mock
    private ClientService clientService;

    @InjectMocks
    private ClientController clientController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateClient() {
        ClientCreateDto createDto = new ClientCreateDto();
        ClientResponseDto responseDto = new ClientResponseDto();
        when(clientService.createClient(createDto)).thenReturn(responseDto);

        ResponseEntity<ClientResponseDto> response = clientController.createClient(createDto);

        assertEquals(201, response.getStatusCodeValue());
        assertEquals(responseDto, response.getBody());
        verify(clientService, times(1)).createClient(createDto);
    }
}
