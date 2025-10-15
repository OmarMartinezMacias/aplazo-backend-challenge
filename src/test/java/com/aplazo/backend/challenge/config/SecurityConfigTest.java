package com.aplazo.backend.challenge.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Base64;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    private String basicAuth(String username, String password) {
        String auth = username + ":" + password;
        return "Basic " + Base64.getEncoder().encodeToString(auth.getBytes());
    }

    @Test
    void shouldRejectUnauthorizedAccessToClientsEndpoint() throws Exception {
        mockMvc.perform(get("/v1/clients"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldAllowAccessToClientsEndpointWithValidCredentials() throws Exception {
        mockMvc.perform(post("/v1/clients")
                .header(HttpHeaders.AUTHORIZATION, basicAuth("admin", "admin123")));
    }

    @Test
    void shouldRejectAccessWithInvalidCredentials() throws Exception {
        mockMvc.perform(get("/v1/clients")
                .header(HttpHeaders.AUTHORIZATION, basicAuth("admin", "wrongpass")))
                .andExpect(status().isUnauthorized());
    }
}