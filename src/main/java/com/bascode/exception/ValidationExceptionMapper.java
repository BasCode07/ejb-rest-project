/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.exception;

/**
 *
 * @author bascode-dev
 */
import com.bascode.dto.ApiError;
import com.bascode.dto.ApiResponse;
import com.bascode.utils.ErrorCodes;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.stream.Collectors;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException ex) {
        // Collect all validation errors into one string
        String details = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.joining(", "));

        ApiError error = new ApiError(ErrorCodes.VALIDATION_ERROR, details);

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(ApiResponse.fail(error))
                .build();
    }
}

