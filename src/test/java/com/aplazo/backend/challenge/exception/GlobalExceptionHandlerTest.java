package com.aplazo.backend.challenge.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GlobalExceptionHandlerTest {

    @Test
    void testHandleBadRequest() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        BadRequestException exception = new BadRequestException("Invalid input");

        ResponseEntity<Map<String, String>> response = handler.handleBadRequest(exception);

        assertEquals(400, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("Bad Request", response.getBody().get("error"));
        assertEquals("Invalid input", response.getBody().get("message"));
    }

}