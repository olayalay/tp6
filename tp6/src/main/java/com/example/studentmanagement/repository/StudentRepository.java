package com.example.studentmanagement.repository;

import java.util.Collection;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Repository pour la gestion des étudiants en base de données
 * 
 * Cette interface étend JpaRepository et fournit les opérations CRUD
 * ainsi que des requêtes personnalisées pour interroger les étudiants.
 * 
 * @author Équipe de développement TP6
 * @version 1.0
 * @since 2024-12
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    /**
     * Recherche d'un étudiant par son identifiant
     * 
     * Cette méthode interroge la base de données pour trouver un étudiant
     * dont l'ID correspond à celui fourni en paramètre.
     * 
     * @param id l'identifiant de l'étudiant à rechercher
     * @return l'étudiant trouvé, ou null s'il n'existe pas
     */
    Student findById(int id);

    /**
     * Requête personnalisée pour compter les étudiants par année de naissance
     * 
     * Cette requête JPQL utilise la fonction YEAR() pour extraire l'année
     * de la date de naissance et compte le nombre d'étudiants nés chaque année.
     * 
     * Exemple de résultat :
     * [[1999, 5], [2000, 8], [2001, 3]]
     * Signifie : 5 étudiants nés en 1999, 8 en 2000, 3 en 2001
     * 
     * @return une collection de tableaux contenant (année, nombre d'étudiants)
     */
    @Query("SELECT YEAR(s.dateNaissance), COUNT(s) FROM Student s GROUP BY YEAR(s.dateNaissance)")
    Collection<Object[]> findNbrStudentByYear();
}
