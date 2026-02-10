/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.utils;

/**
 *
 * @author bascode-dev
 */
/**
 * Central place for all error codes.
 * Prevents typos and inconsistencies.
 */
public final class ErrorCodes {

    private ErrorCodes() {}

    public static final String AUTH_INVALID_CREDENTIALS = "AUTH_INVALID_CREDENTIALS";
    public static final String AUTH_ACCOUNT_LOCKED = "AUTH_ACCOUNT_LOCKED";
    public static final String AUTH_ACCOUNT_DISABLED = "AUTH_ACCOUNT_DISABLED";
    public static final String SYSTEM_DATABASE_FAILURE = "SYSTEM_DATABASE_FAILURE";
    public static final String VALIDATION_EMAIL_REQUIRED = "VALIDATION_EMAIL_REQUIRED";
    public static final String VALIDATION_ERROR = "VALIDATION_ERROR";
    public static final String INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    public static final String EMAIL_ALREADY_EXISTS = "EMAIL_ALREADY_EXISTS";
    public static final String PASSWORD_DO_NOT_MATCH = "PASSWORD_DO_NOT_MATCH";
    public static final String ACCOUNT_NOT_FOUND = "ACCOUNT_NOT_FOUND";
}

