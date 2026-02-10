/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bascode.config;

/**
 *
 * @author bascode-dev
 */

//import jakarta.annotation.PostConstruct;
//import jakarta.ejb.Singleton;
//import jakarta.ejb.Startup;
//import jakarta.ejb.TransactionManagement;
//import jakarta.ejb.TransactionManagementType;
//import javax.sql.DataSource;
//import jakarta.annotation.Resource;
//import org.flywaydb.core.Flyway;
//
//@Singleton
//@Startup
//@TransactionManagement(TransactionManagementType.BEAN) // Prevent EJB transaction interference
//public class FlywayIntegrator {
//
//    @Resource(lookup = "java:/AccountDS")
//    private DataSource dataSource;
//
//    @PostConstruct
//    public void init() {
//        System.out.println(">>> [FLYWAY] Running migration...");
//        try {
//            Flyway flyway = Flyway.configure()
//                .dataSource(dataSource)
//                .locations("classpath:db/migration")
//                .baselineOnMigrate(true)
//                .load();
//            flyway.migrate();
//            System.out.println(">>> [FLYWAY] Migration successful.");
//        } catch (Exception e) {
//            // Throwing a RuntimeException here will stop the deployment
//            throw new RuntimeException("Flyway migration failed", e);
//        }
//    }
//}


//import jakarta.annotation.Resource;
//import jakarta.servlet.ServletContextEvent;
//import jakarta.servlet.ServletContextListener;
//import jakarta.servlet.annotation.WebListener;
//import javax.sql.DataSource;
//import org.flywaydb.core.Flyway;
//
//@WebListener
//public class FlywayIntegrator implements ServletContextListener {
//
//    @Resource(lookup = "java:/AccountDS")
//    private DataSource dataSource;
//
//    @Override
//    public void contextInitialized(ServletContextEvent sce) {
//        System.out.println(">>> [FLYWAY] Starting migration before Hibernate validation...");
//        try {
//            Flyway flyway = Flyway.configure()
//                .dataSource(dataSource)
//                .locations("classpath:db/migration")
//                .baselineOnMigrate(true)
//                .load();
//            
//            flyway.migrate();
//            System.out.println(">>> [FLYWAY] Migration successful.");
//        } catch (Exception e) {
//            System.err.println(">>> [FLYWAY] CRITICAL ERROR during startup: " + e.getMessage());
//            // In a production app, you might want to throw a RuntimeException here
//            // to stop the deployment if the DB isn't ready.
//        }
//    }
//
//    @Override
//    public void contextDestroyed(ServletContextEvent sce) {
//        // No action needed on shutdown
//    }
//}
