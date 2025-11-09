package com.tecsup.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class PrjCrudSpringBootApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(PrjCrudSpringBootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        System.out.println("\n==============================================");
        System.out.println("🔐 VERIFICANDO CREDENCIALES DE USUARIOS");
        System.out.println("==============================================\n");
        
        // Hashes actuales de import.sql
        String hashRonaldo = "$2a$10$3s1H9clD8qgvYj1xE5qzl.vuzw48d8ipy4ygG4orkov8jEAnbmc2y";
        String hashAdmin = "$2a$10$Zxdq/nbnCmskux90bXVDhegGSVMja0qUqhN1.POaDlvQvuwXhHp9e";
        
        // Contraseñas comunes a probar
        String[] passwords = {"12345", "admin", "password", "56789", "tecsup", "123456", "ronaldo"};
        
        System.out.println("Usuario: RONALDO");
        verificarPassword(encoder, hashRonaldo, passwords);
        
        System.out.println("\nUsuario: ADMIN");
        verificarPassword(encoder, hashAdmin, passwords);
        
        System.out.println("\n==============================================");
        System.out.println("📊 BASE DE DATOS H2");
        System.out.println("==============================================");
        System.out.println("URL:      jdbc:h2:mem:escueladb");
        System.out.println("Username: tecsup");
        System.out.println("Password: 1234");
        System.out.println("Console:  http://localhost:8086/h2-console");
        System.out.println("==============================================\n");
    }
    
    private void verificarPassword(BCryptPasswordEncoder encoder, String hash, String[] passwords) {
        for (String pass : passwords) {
            if (encoder.matches(pass, hash)) {
                System.out.println("✅ Password: " + pass);
                return;
            }
        }
        System.out.println("❌ Password no encontrada en las comunes");
    }
}
