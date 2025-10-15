package com.aplazo.backend.challenge.service;

import com.aplazo.backend.challenge.Model.Client;
import com.aplazo.backend.challenge.controller.ClientController;
import com.aplazo.backend.challenge.dto.ClientCreateDto;
import com.aplazo.backend.challenge.dto.ClientResponseDto;
import com.aplazo.backend.challenge.exception.BadRequestException;
import com.aplazo.backend.challenge.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private static final Logger logger = LoggerFactory.getLogger(ClientController.class);

    private final ClientRepository clientRepository;

    public ClientResponseDto createClient(ClientCreateDto dto) {
        logger.info("Creating new client in DB");
        LocalDate birthDate;
        try {
            birthDate = LocalDate.parse(dto.getBirthDate().replace("/", "-"));
        } catch (Exception e) {
            throw new BadRequestException("Invalid date format (expected YYYY/MM/DD)");
        }

        int age = Period.between(birthDate, LocalDate.now()).getYears();
        BigDecimal credit;
        if (age < 18 || age > 65) {
            throw new BadRequestException("Client not accepted (must be 18–65)");
        } else if (age <= 25) {
            credit = BigDecimal.valueOf(3000);
        } else if (age <= 30) {
            credit = BigDecimal.valueOf(5000);
        } else {
            credit = BigDecimal.valueOf(8000);
        }

        Client c = Client.builder()
                .name(dto.getName())
                .birthDate(birthDate)
                .creditLimit(credit)
                .creditAvailable(credit)
                .createdAt(LocalDate.now())
                .build();

        clientRepository.save(c);
        return ClientResponseDto.builder()
                .idClient(c.getId())
                .assignedCreditAmount(credit.doubleValue())
                .build();
    }

    public List<Client> findAllClients () {
        return clientRepository.findAll();
    }
}