//package com.exampleSecurityv1.demo.config;
//
//import com.exampleSecurityv1.demo.service.CustomUserDetallisService;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//
//@Component
//public class DataLoader implements CommandLineRunner {
//
//    private final CustomUserDetallisService userService;
//
//    public DataLoader(CustomUserDetallisService userService) {
//        this.userService = userService;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        try { userService.createUser("ta", "password123", Arrays.asList("USER")); } catch (Exception ignored) {}
//        try { userService.createUser("niem", "password123", Arrays.asList("USER")); } catch (Exception ignored) {}
//    }
//}