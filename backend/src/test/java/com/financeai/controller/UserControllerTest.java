package com.financeai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.UserResponse;
import com.financeai.service.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should return all users")
    void shouldReturnAllUsers() throws Exception {

        UserResponse user1 = UserResponse.builder()
                .id(1L)
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .role("ROLE_ADMIN")
                .build();

        UserResponse user2 = UserResponse.builder()
                .id(2L)
                .firstName("Rahul")
                .lastName("Sharma")
                .email("rahul@gmail.com")
                .role("ROLE_USER")
                .build();

        when(userService.getAllUsers())
                .thenReturn(List.of(user1, user2));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].email")
                        .value("tarun@gmail.com"))
                .andExpect(jsonPath("$[1].email")
                        .value("rahul@gmail.com"));

        verify(userService).getAllUsers();
    }

    @Test
    @DisplayName("Should return user by id")
    void shouldReturnUserById() throws Exception {

        UserResponse response = UserResponse.builder()
                .id(1L)
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .role("ROLE_ADMIN")
                .build();

        when(userService.getUserById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName")
                        .value("Tarun"))
                .andExpect(jsonPath("$.lastName")
                        .value("Kumar"))
                .andExpect(jsonPath("$.email")
                        .value("tarun@gmail.com"))
                .andExpect(jsonPath("$.role")
                        .value("ROLE_ADMIN"));

        verify(userService).getUserById(1L);
    }

    @Test
    @DisplayName("Should delete user successfully")
    void shouldDeleteUserSuccessfully() throws Exception {

        doNothing().when(userService).deleteUser(1L);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());

        verify(userService).deleteUser(1L);
    }

}