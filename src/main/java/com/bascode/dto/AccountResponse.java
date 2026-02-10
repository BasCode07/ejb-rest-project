/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.dto;

import java.util.List;

/**
 *
 * @author bascode-dev
 */
public class AccountResponse {
    private Long id;
    private List<String> roles;
    private String username;
    private String email;
    private boolean  isAuthenticated;

   public AccountResponse(Long id, List<String> roles, String username) {
        this.id = id;
        this.roles = roles;
        this.username = username;
    }
   
     public AccountResponse(Long id, List<String> roles,
             String username, String email, boolean isAuthenticated) {
        this.id = id;
        this.roles = roles;
        this.username = username;
        this.email = email;
        this.isAuthenticated = isAuthenticated;
    }

   
   
    public Long getId() {
        return id;
    }

    public List<String> getRoles() {
        return roles;
    }

    
    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public boolean isIsAuthenticated() {
        return isAuthenticated;
    }

}
