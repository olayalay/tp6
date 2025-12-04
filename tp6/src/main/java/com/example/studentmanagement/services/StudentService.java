package com.example.studentmanagement.services;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Service pour la gestion des étudiants
 * 
 * Cette classe contient la logique métier pour les opérations sur les étudiants.
 * Elle fait l'intermédiaire entre le contrôleur et le repository.
 * 
 * @author Équipe de développement TP6
 * @version 1.0
 * @since 2024-12
 */
@Service
public class StudentService {

    /**
     * Injection du repository StudentRepository
     * Permet l'accès à la base de données
     */
    @Autowired
    private StudentRepository studentRepository;

    /**
     * Sauvegarde ou met à jour un étudiant en base de données
     * 
     * Si l'étudiant n'a pas d'ID, il est créé.
     * Si l'étudiant a un ID existant, il est mis à jour.
     * 
     * @param student l'objet Student à sauvegarder
     * @return l'étudiant sauvegardé avec son ID généré
     */
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    /**
     * Supprime un étudiant de la base de données par son identifiant
     * 
     * Vérifie d'abord si l'étudiant existe avant de le supprimer.
     * 
     * @param id l'identifiant de l'étudiant à supprimer
     * @return true si la suppression a réussi, false si l'étudiant n'existe pas
     */
    public boolean delete(int id) {
        // Recherche l'étudiant par son ID
        Optional<Student> studentOptional = Optional.ofNullable(studentRepository.findById(id));
        
        // Vérifie si l'étudiant existe
        if (studentOptional.isPresent()) {
            // Supprime l'étudiant s'il existe
            studentRepository.delete(studentOptional.get());
            return true;
        } else {
            // Retourne false si l'étudiant n'existe pas
            return false;
        }
    }

    /**
     * Récupère tous les étudiants de la base de données
     * 
     * @return une liste de tous les étudiants
     */
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /**
     * Compte le nombre total d'étudiants en base de données
     * 
     * @return le nombre total d'étudiants
     */
    public long countStudents() {
        return studentRepository.count();
    }

    /**
     * Récupère le nombre d'étudiants groupés par année de naissance
     * 
     * Utilise une requête personnalisée du repository pour grouper
     * les étudiants par année et compter le nombre dans chaque groupe.
     * 
     * @return une collection contenant des paires (année, nombre)
     */
    public Collection<?> findNbrStudentByYear() {
        return studentRepository.findNbrStudentByYear();
    }
}
