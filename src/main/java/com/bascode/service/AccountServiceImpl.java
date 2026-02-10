/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.service;


import com.bascode.dto.AccountResponse;
import com.bascode.dto.LoginRequest;
import com.bascode.dto.RegisterRequest;
import com.bascode.entity.Account;
import com.bascode.entity.Role;
import com.bascode.exception.BusinessException;
import com.bascode.repository.AccountRepository;
import com.bascode.repository.RoleRepository;
import com.bascode.security.PasswordHasher;
import com.bascode.utils.ErrorCodes;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 *
 * @author bascode-dev
 */
@Stateless
public class AccountServiceImpl implements AccountService {

    @Inject
    private AccountRepository repository;
    
    @Inject
    private RoleRepository roleRepository;
    
    @Inject
    private Validator validator;
    
    
    
    @Override
    public AccountResponse register(RegisterRequest req) {

          if (repository.findByEmail(req.email()).isPresent()) {
            throw new BusinessException(ErrorCodes.EMAIL_ALREADY_EXISTS);
        }
        
        if (req.password() == null || !req.password().trim().equals(req.comfirmPassword())) {
             throw new BusinessException(ErrorCodes.PASSWORD_DO_NOT_MATCH);
        }
        
       
     Role userRole = roleRepository.findByName("USER")
    .orElseGet(() -> {
        // 2. If not found, create and save a new one
        Role newRole = new Role();
        newRole.setName("USER");
        return roleRepository.save(newRole);
        
    });
        
        Account account = new Account();
        account.setUsername(req.username());
        account.setEmail(req.email());
        account.setPassword(PasswordHasher.hash(req.password()));
        account.getRoles().add(userRole);
        
        validate(account);
        repository.save(account);
        
         List<String> roleNames = account.getRoles().stream()
        .map(Role::getName)
        .collect(Collectors.toList());
        
        AccountResponse response = new AccountResponse(
        account.getId(), 
        roleNames,
        account.getUsername()      
    );
        return response;
    }


    @Override
    public AccountResponse login(LoginRequest req) {
          Account account = repository.findByEmail(req.email())
                .orElseThrow(() ->
                    new BusinessException(ErrorCodes.VALIDATION_EMAIL_REQUIRED));
          
            if (!PasswordHasher.verify(req.password(), account.getPassword())) {
            throw new BusinessException(ErrorCodes.AUTH_INVALID_CREDENTIALS);
        }
      
     account.setIsAuthenticated(true);
     List<String> roleNames = account.getRoles().stream()
    .map(Role::getName)
    .collect(Collectors.toList());
        AccountResponse response = new AccountResponse(
        account.getId(), 
        roleNames,
        account.getUsername(),
        account.getEmail(),
        account.isIsAuthenticated()
    );
    return response;
    }
  
    
        private void validate(Account account) {
            Set<ConstraintViolation<Account>> violations = validator.validate(account);
        if (!violations.isEmpty()) {
            throw new BusinessException(
                violations.iterator().next().getMessage());
        }
    }
    
}
