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
 * All REST responses must use this wrapper.
 * This guarantees consistency across the system.
 */
public class ApiResponse<T> {

    private boolean success;
    private T data;
    private ApiError error;

    
    private ApiResponse() {}
    // Success response
    public static <T> ApiResponse<T> ok(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.success = true;
        response.data = data;
        return response;
    }

    // Error response
    public static ApiResponse<?> fail(ApiError error) {
        ApiResponse<?> response = new ApiResponse<>();
        response.success = false;
        response.error = error;
        return response;
    }

    public boolean isSuccess() {
        return success;
    }

    public T getData() {
        return data;
    }

    public ApiError getError() {
        return error;
    }

    
}

