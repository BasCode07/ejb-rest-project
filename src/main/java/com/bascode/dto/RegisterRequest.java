/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 *
 * @author bascode-dev
 */

public record RegisterRequest(
    @NotBlank(message = "username is required")
    @Size(min = 3, message = "username must be at least 3 characters long")
    String username,
        
    @NotBlank(message = "email is required")
    @Email(message = "enter valid email")
    String email,
    
    @NotBlank(message = "password is required")
    @Size(min = 6, message = "password must be at least 6 characters long")
    String password,
    
    @NotBlank(message = "confirm password is required")
    String comfirmPassword
) {}
