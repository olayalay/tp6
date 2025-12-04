package com.example.studentmanagement.controllers;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des étudiants
 * 
 * Fournit les endpoints API pour :
 * - Créer un nouvel étudiant
 * - Récupérer tous les étudiants
 * - Supprimer un étudiant
 * - Compter les étudiants
 * - Analyser les étudiants par année de naissance
 * 
 * @author Équipe de développement TP6
 * @version 1.0
 * @since 2024-12
 */
@RestController
@RequestMapping("students")
public class StudentController {

    /**
     * Injection du service StudentService
     * Permet l'accès à la logique métier
     */
    @Autowired
    private StudentService studentService;

    /**
     * Endpoint POST - Créer et sauvegarder un nouvel étudiant
     * 
     * URL : POST /students/save
     * Exemple de JSON :
     * {
     *   "nom": "Dupont",
     *   "prenom": "Jean",
     *   "dateNaissance": "2000-05-15"
     * }
     * 
     * @param student l'objet Student reçu du client
     * @return ResponseEntity avec le code 201 (CREATED) et l'étudiant créé
     */
    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody Student student) {
        // Appelle le service pour sauvegarder l'étudiant
        Student savedStudent = studentService.save(student);
        
        // Retourne la réponse avec le code HTTP 201 (CREATED)
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    /**
     * Endpoint DELETE - Supprimer un étudiant par son identifiant
     * 
     * URL : DELETE /students/delete/{id}
     * Exemple : DELETE /students/delete/5
     * 
     * @param id l'identifiant de l'étudiant à supprimer (extrait de l'URL)
     * @return ResponseEntity avec le code 204 (NO_CONTENT) si succès,
     *         ou 404 (NOT_FOUND) si l'étudiant n'existe pas
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        // Appelle le service pour supprimer l'étudiant
        boolean deleted = studentService.delete(id);
        
        // Vérifie si la suppression a réussi
        if (deleted) {
            // Retourne le code HTTP 204 (NO_CONTENT) en cas de succès
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // Retourne le code HTTP 404 (NOT_FOUND) si l'étudiant n'existe pas
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Endpoint GET - Récupérer tous les étudiants
     * 
     * URL : GET /students/all
     * 
     * @return ResponseEntity avec le code 200 (OK) et la liste de tous les étudiants
     */
    @GetMapping("/all")
    public ResponseEntity<List<Student>> findAll() {
        // Appelle le service pour récupérer tous les étudiants
        List<Student> students = studentService.findAll();
        
        // Retourne la réponse avec le code HTTP 200 (OK)
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    /**
     * Endpoint GET - Compter le nombre total d'étudiants
     * 
     * URL : GET /students/count
     * Exemple de réponse : 25
     * 
     * @return ResponseEntity avec le code 200 (OK) et le nombre d'étudiants
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countStudent() {
        // Appelle le service pour compter les étudiants
        long count = studentService.countStudents();
        
        // Retourne la réponse avec le code HTTP 200 (OK)
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    /**
     * Endpoint GET - Récupérer le nombre d'étudiants par année de naissance
     * 
     * URL : GET /students/byYear
     * Exemple de réponse : [[1999, 5], [2000, 8], [2001, 3]]
     * Signifie : 5 étudiants nés en 1999, 8 en 2000, 3 en 2001
     * 
     * @return ResponseEntity avec le code 200 (OK) et les groupes année/nombre
     */
    @GetMapping("/byYear")
    public ResponseEntity<Collection<?>> findByYear() {
        // Appelle le service pour récupérer les étudiants groupés par année
        Collection<?> studentsByYear = studentService.findNbrStudentByYear();
        
        // Retourne la réponse avec le code HTTP 200 (OK)
        return new ResponseEntity<>(studentsByYear, HttpStatus.OK);
    }
}
