package com.aplazo.backend.challenge.controller;

import com.aplazo.backend.challenge.Model.Client;
import com.aplazo.backend.challenge.dto.ClientCreateDto;
import com.aplazo.backend.challenge.dto.ClientResponseDto;
import com.aplazo.backend.challenge.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/")
@RequiredArgsConstructor
public class ClientController {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);
    private final ClientService clientService;

    @PostMapping("clients")
    public ResponseEntity<ClientResponseDto> createClient(@RequestBody ClientCreateDto createDto) {
        logger.info("Incoming request for client: {}", createDto.getName());
        ClientResponseDto response = clientService.createClient(createDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("findAllClients")
    public ResponseEntity<List<Client>> findAllUser() {
        List<Client> clientList = clientService.findAllClients();
        return ResponseEntity.ok().body(clientList);
    }
}