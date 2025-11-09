package com.tecsup.demo.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utilidad para generar y verificar contraseñas BCrypt
 * 
 * USO:
 * 1. Para generar una nueva contraseña: ejecuta main() y modifica la variable 'passwordToEncode'
 * 2. Para verificar una contraseña: descomenta la sección de verificación
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("=== GENERADOR Y VERIFICADOR DE CONTRASEÑAS BCRYPT ===\n");

        // ==========================================
        // GENERAR NUEVAS CONTRASEÑAS
        // ==========================================
        System.out.println("📝 GENERANDO NUEVAS CONTRASEÑAS:\n");
        
        String[] passwordsToEncode = {"12345", "admin", "password", "56789", "tecsup"};
        
        for (String password : passwordsToEncode) {
            String encoded = encoder.encode(password);
            System.out.println("Password: " + password);
            System.out.println("BCrypt:   " + encoded);
            System.out.println();
        }

        // ==========================================
        // VERIFICAR CONTRASEÑAS EXISTENTES
        // ==========================================
        System.out.println("\n🔍 VERIFICANDO CONTRASEÑAS EXISTENTES EN import.sql:\n");

        // Hashes actuales de la base de datos (desde import.sql)
        String hashRonaldo = "$2a$10$3s1H9clD8qgvYj1xE5qzl.vuzw48d8ipy4ygG4orkov8jEAnbmc2y";
        String hashAdmin = "$2a$10$Zxdq/nbnCmskux90bXVDhegGSVMja0qUqhN1.POaDlvQvuwXhHp9e";

        // Contraseñas comunes a probar
        String[] commonPasswords = {"12345", "admin", "password", "56789", "tecsup", "123456", "ronaldo"};

        System.out.println("Usuario: RONALDO");
        System.out.println("Hash: " + hashRonaldo);
        checkPasswords(encoder, hashRonaldo, commonPasswords);

        System.out.println("\nUsuario: ADMIN");
        System.out.println("Hash: " + hashAdmin);
        checkPasswords(encoder, hashAdmin, commonPasswords);

        System.out.println("\n=== FIN ===");
    }

    /**
     * Verifica múltiples contraseñas contra un hash
     */
    private static void checkPasswords(BCryptPasswordEncoder encoder, String hash, String[] passwords) {
        boolean found = false;
        
        for (String password : passwords) {
            if (encoder.matches(password, hash)) {
                System.out.println("✅ CONTRASEÑA ENCONTRADA: '" + password + "'");
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("❌ Ninguna contraseña común coincide");
            System.out.println("   Contraseñas probadas: " + String.join(", ", passwords));
        }
    }

    /**
     * Método auxiliar para verificar una contraseña específica
     */
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(plainPassword, hashedPassword);
    }

    /**
     * Método auxiliar para generar una contraseña
     */
    public static String generatePassword(String plainPassword) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(plainPassword);
    }
}
