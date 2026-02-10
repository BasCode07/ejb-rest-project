/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.dto;

import jakarta.validation.constraints.NotBlank;

/**
 *
 * @author bascode-dev
 */
public record LoginRequest(
        
    @NotBlank(message = "email is required")
    String email,
    
    @NotBlank(message = "password is required")
    String password
) {}
