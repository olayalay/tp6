package com.example.studentmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée principal de l'application Spring Boot
 * Cette classe démarre l'application de gestion des étudiants
 * 
 * @author Équipe de développement TP6
 * @version 1.0
 * @since 2024-12
 */
@SpringBootApplication
public class Tp6SpringBootSwaggerApplication {

    /**
     * Méthode main - Initialise et démarre l'application Spring Boot
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(Tp6SpringBootSwaggerApplication.class, args);
    }

}
