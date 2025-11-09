//
//package com.library.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import com.library.dto.request.LoginRequest;
//import com.library.dto.request.RegisterRequest;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.MockMvc;
//
//
//import org.springframework.transaction.annotation.Transactional;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@ActiveProfiles("test")
//@Transactional
//@DisplayName("Authentication Controller Integration Tests")
//class AuthControllerIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Test
//    @DisplayName("Should register client successfully")
//    void shouldRegisterClientSuccessfully() throws Exception {
//        RegisterRequest request = RegisterRequest.builder()
//                .email("newclient@test.com")
//                .password("password123")
//                .firstName("New")
//                .lastName("Client")
//                .phoneNumber("1234567890")
//                .build();
//
//        mockMvc.perform(post("/api/v1/auth/register/client")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.success").value(true))
//                .andExpect(jsonPath("$.data.token").exists())
//                .andExpect(jsonPath("$.data.email").value("newclient@test.com"));
//    }
//
//    @Test
//    @DisplayName("Should login successfully")
//    void shouldLoginSuccessfully() throws Exception {
//        LoginRequest request = LoginRequest.builder()
//                .email("client1@library.com")
//                .password("password123")
//                .build();
//
//        mockMvc.perform(post("/api/v1/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.success").value(true))
//                .andExpect(jsonPath("$.data.token").exists());
//    }
//
//    @Test
//    @DisplayName("Should fail login with invalid credentials")
//    void shouldFailLoginWithInvalidCredentials() throws Exception {
//        LoginRequest request = LoginRequest.builder()
//                .email("client1@library.com")
//                .password("wrongpassword")
//                .build();
//
//        mockMvc.perform(post("/api/v1/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isUnauthorized())
//                .andExpect(jsonPath("$.success").value(false));
//    }
//}