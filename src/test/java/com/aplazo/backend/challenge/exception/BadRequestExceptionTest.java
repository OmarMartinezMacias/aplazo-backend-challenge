package com.aplazo.backend.challenge.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class BadRequestExceptionTest {

    @Test
    void shouldStoreProvidedMessage() {
        String expectedMessage = "Invalid data";
        BadRequestException exception = new BadRequestException(expectedMessage);

        assertEquals(expectedMessage, exception.getMessage(), "Exception message should match the input");
    }

    @Test
    void shouldHaveBadRequestResponseStatus() {
        ResponseStatus status = BadRequestException.class.getAnnotation(ResponseStatus.class);
        assertNotNull(status, "Class should be annotated with @ResponseStatus");
        assertEquals(HttpStatus.BAD_REQUEST, status.value(), "HTTP status should be 400 BAD_REQUEST");
    }
}
