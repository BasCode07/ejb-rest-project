/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.i18n;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 *
 * @author bascode-dev
 */
/**
 * Loads localized messages from property files.
 * This class hides Java ResourceBundle complexity.
 */
@ApplicationScoped
public class ResourceBundleProvider {

    public String getMessage(String errorCode, Locale locale) {
        try {
            // Fallback to English if locale is null
            Locale targetLocale = (locale != null) ? locale : Locale.ENGLISH;
            ResourceBundle bundle = ResourceBundle.getBundle("messages", targetLocale);
            return bundle.getString(errorCode);
        } catch (MissingResourceException e) {
            // If the code isn't in the bundle, return the code itself as a fallback
            return errorCode;
        }
    }
}

