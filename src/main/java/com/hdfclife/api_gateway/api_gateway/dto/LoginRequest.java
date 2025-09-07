package com.hdfclife.api_gateway.api_gateway.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequest {

    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3, message = "Username cannot be empty")
    private String username;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 3, message = "Password cannot be empty")
    private String password;

    // Getters and Setters

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}