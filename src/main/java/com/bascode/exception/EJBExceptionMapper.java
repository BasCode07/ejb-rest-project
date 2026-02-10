/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.exception;

import com.bascode.dto.ApiError;
import com.bascode.dto.ApiResponse;
import com.bascode.utils.ErrorCodes;
import jakarta.ejb.EJBException;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author bascode-dev
 */
   
 
@Provider
public class EJBExceptionMapper implements ExceptionMapper<EJBException> {
     private static final Logger LOG = Logger.getLogger(com.bascode.exception.EJBExceptionMapper.class.getName());
     
     
    @Inject
    private BusinessExceptionMapper businessMapper; // Inject the other mapper to reuse logic
    @Inject
    private ValidationExceptionMapper validationMapper;

    @Override
    public Response toResponse(EJBException ex) {
        Throwable cause = ex.getCause();

        // 1. Check if the wrapped exception is a BusinessException
        if (cause instanceof BusinessException) {
            return businessMapper.toResponse((BusinessException) cause);
        }

        // 2. Check if it's a Validation exception (if thrown from EJB layer)
        if (cause instanceof ConstraintViolationException) {
            return validationMapper.toResponse((ConstraintViolationException) cause);
        }

        // 3. Fallback for genuine system failures (DB down, NullPointer, etc.)
        ApiError error = new ApiError(ErrorCodes.INTERNAL_SERVER_ERROR, "A technical error occurred.");
        LOG.log(Level.SEVERE, "EJB Technical Failure: ", cause);
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                       .entity(ApiResponse.fail(error))
                       .build();
    }
}

     
     
     
     
     
     
    
//@Provider
//public class EJBExceptionMapper implements ExceptionMapper<EJBException> {
//    private static final Logger LOG = Logger.getLogger(EJBExceptionMapper.class.getName());
//
//@Override
//    public Response toResponse(EJBException ex) {
//        // 1. Get the actual cause (the error inside the wrapper)
//        Throwable cause = ex.getCause();
//
//        // 2. If it's custom business error, return the specific message!
//        if (cause instanceof BusinessException) {
//            return Response.status(Response.Status.BAD_REQUEST)
//                           .entity(new ApiResponse(false, cause.getMessage()))
//                           .build();
//        }
//
//        // 3. Otherwise, it's a real technical failure (like the missing table)
//        LOG.log(Level.SEVERE, "EJB Technical Failure: ", cause);
//        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
//                       .entity(new ApiResponse(false, "An unexpected technical error occurred."))
//                       .build();
//    }
//}

