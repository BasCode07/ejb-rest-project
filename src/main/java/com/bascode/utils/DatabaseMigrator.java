///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package com.bascode.utils;
//
//
//import jakarta.annotation.PostConstruct;
//import jakarta.annotation.Resource;
//import jakarta.ejb.Singleton;
//import jakarta.ejb.Startup;
//import jakarta.ejb.TransactionAttribute;
//import jakarta.ejb.TransactionAttributeType;
//import javax.sql.DataSource;
//
//
//import org.flywaydb.core.Flyway;
//
///**
// *
// * @author bascode-dev
// */
//@Singleton
//@Startup
//@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
//public class DatabaseMigrator {
//
//    @Resource(lookup = "java:/AccountDS")
//    private DataSource dataSource;
//
//    @PostConstruct
//    public void migrate() {
//        try {
//            System.out.println("--- Flyway Migration Starting ---");
//            
//            Flyway flyway = Flyway.configure()
//                .dataSource(dataSource)
//                .locations("classpath:db/migration") // Explicitly tell it where to look
//                .baselineOnMigrate(true)             // Critical if tables already exist
//                .load();
//            
//            flyway.migrate();
//            
//            System.out.println("--- Flyway Migration Finished Successfully ---");
//        } catch (Exception e) {
//            System.err.println("--- FLYWAY ERROR DETECTED ---");
//            System.err.println("Reason: " + e.getMessage());
//            e.printStackTrace(); 
//            // We don't re-throw 'e' so the server can finish starting up
//        }
//    }
//}
