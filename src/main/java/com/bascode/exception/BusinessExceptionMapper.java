/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.exception;

import com.bascode.dto.ApiError;
import com.bascode.dto.ApiResponse;
import com.bascode.i18n.ResourceBundleProvider;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Locale;


/**
 *
 * @author bascode-dev
 */
/**
 * Converts BusinessException into HTTP responses.
 * This is where i18n happens.
 */
@Provider
public class BusinessExceptionMapper
        implements ExceptionMapper<BusinessException> {

    @Inject
    private ResourceBundleProvider bundleProvider;
    
    @Context
    private HttpHeaders headers;

    @Override
    public Response toResponse(BusinessException ex) {
        Locale userLocale = headers.getAcceptableLanguages().get(0);
        // 1️⃣ Get localized message using error code
        
        String localizedMessage = bundleProvider.getMessage(ex.getErrorCode(), userLocale);
        ApiError error = new ApiError(
                ex.getErrorCode(),
                localizedMessage
        );

        return Response
                .status(Response.Status.BAD_REQUEST)
                .entity(ApiResponse.fail(error))
                .build();
    }
}

