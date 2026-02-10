/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.repository;

import com.bascode.entity.Role;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Optional;

/**
 *
 * @author bascode-dev
 */
@Stateless
public class RoleRepository {
    
    @PersistenceContext(unitName = "AccountPU")
    private EntityManager em;
    
      public Role save(Role roles) {
        em.persist(roles);
        return roles;
    }
    
         public Optional<Role> findByName(String name) {
        return em.createQuery(
                "SELECT r FROM Role r WHERE r.name = :name", Role.class)
                .setParameter("name", name)
                .getResultStream()
                .findFirst();
    }
    
}
