/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.service;
import com.bascode.dto.AccountResponse;
import com.bascode.dto.LoginRequest;
import com.bascode.dto.RegisterRequest;
import com.bascode.entity.Account;

/**
 *
 * @author bascode-dev
 */
public interface AccountService {
    AccountResponse register(RegisterRequest req);
    AccountResponse login(LoginRequest req);
}
