package com.example.studentmanagement.entity;

import jakarta.persistence.*;
import java.util.Date;

/**
 * Entité Student - Représente un étudiant dans la base de données
 * 
 * Attributs :
 * - id : Identifiant unique généré automatiquement
 * - nom : Nom de famille de l'étudiant
 * - prenom : Prénom de l'étudiant
 * - dateNaissance : Date de naissance de l'étudiant
 * 
 * @author Équipe de développement TP6
 * @version 1.0
 * @since 2024-12
 */
@Entity
public class Student {
    
    /**
     * Identifiant unique de l'étudiant
     * Généré automatiquement par la base de données
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    /**
     * Nom de famille de l'étudiant
     */
    private String nom;
    
    /**
     * Prénom de l'étudiant
     */
    private String prenom;

    /**
     * Date de naissance de l'étudiant
     * Stockée sous forme de date dans la base de données
     */
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;

    // Getters et Setters

    /**
     * Récupère l'identifiant de l'étudiant
     * @return l'identifiant unique
     */
    public int getId() {
        return id;
    }

    /**
     * Définit l'identifiant de l'étudiant
     * @param id l'identifiant à définir
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Récupère le nom de l'étudiant
     * @return le nom de famille
     */
    public String getNom() {
        return nom;
    }

    /**
     * Définit le nom de l'étudiant
     * @param nom le nom de famille à définir
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Récupère le prénom de l'étudiant
     * @return le prénom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Définit le prénom de l'étudiant
     * @param prenom le prénom à définir
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Récupère la date de naissance de l'étudiant
     * @return la date de naissance
     */
    public Date getDateNaissance() {
        return dateNaissance;
    }

    /**
     * Définit la date de naissance de l'étudiant
     * @param dateNaissance la date de naissance à définir
     */
    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
}
