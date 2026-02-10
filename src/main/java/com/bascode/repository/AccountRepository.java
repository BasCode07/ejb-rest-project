/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.repository;
import com.bascode.entity.Account;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Optional;

/**
 *
 * @author bascode-dev
 */
@Stateless
public class AccountRepository {
   
    @PersistenceContext(unitName = "AccountPU")
    private EntityManager em;
    
      public void save(Account account) {
        em.persist(account);
    }
      
        public Optional<Account> findByEmail(String email) {
        return em.createQuery(
                "SELECT a FROM Account a WHERE a.email = :email", Account.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }
}
