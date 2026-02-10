/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.dto;

/**
 *
 * @author bascode-dev
 */
/**
 * Represents a structured API error.
 * This object is sent to the front end.
 */
public class ApiError {

    // Stable machine-readable code
    private String code;

    // Human-readable, localized message
    private String message;

    public ApiError(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    
}

