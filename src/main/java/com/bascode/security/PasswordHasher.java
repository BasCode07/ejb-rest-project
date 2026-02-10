/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.security;

import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author bascode-dev
 */
public class PasswordHasher {
       // Hash password
    public static String hash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    // Verify password
    public static boolean verify(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }
}
