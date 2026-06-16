package com.example.service;

import com.example.dao.StudentDAO;
import com.example.dao.StudentDAOImpl;
import com.example.model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO dao = new StudentDAOImpl();

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        return dao.findById(id);
    }

    public void addStudent(String nom, String prenom, String email,
                           int age, String niveau, String filiere) {
        if (nom == null || nom.isBlank())
            throw new IllegalArgumentException("Le nom est obligatoire.");
        if (prenom == null || prenom.isBlank())
            throw new IllegalArgumentException("Le prénom est obligatoire.");
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("L'email est obligatoire.");
        if (age <= 0 || age > 100)
            throw new IllegalArgumentException("L'age doit être valide.");

        Student s = new Student();
        s.setNom(nom.trim());
        s.setPrenom(prenom.trim());
        s.setEmail(email.trim());
        s.setAge(age);
        s.setNiveau(niveau == null || niveau.isBlank() ? "DUT1" : niveau.trim());
        s.setFiliere(filiere == null || filiere.isBlank() ? "ISIL" : filiere.trim());

        dao.save(s);
    }

    public void deleteStudent(int id) {
        dao.delete(id);
    }
    public void updateStudent(int id, String nom, String prenom, String email,
                          int age, String niveau, String filiere) {
    if (nom == null || nom.isBlank())
        throw new IllegalArgumentException("Le nom est obligatoire.");
    if (prenom == null || prenom.isBlank())
        throw new IllegalArgumentException("Le prénom est obligatoire.");
    if (email == null || email.isBlank())
        throw new IllegalArgumentException("L'email est obligatoire.");
    if (age <= 0 || age > 100)
        throw new IllegalArgumentException("L'age doit être valide.");

    Student s = new Student();
    s.setId(id);
    s.setNom(nom.trim());
    s.setPrenom(prenom.trim());
    s.setEmail(email.trim());
    s.setAge(age);
    s.setNiveau(niveau == null || niveau.isBlank() ? "DUT1"  : niveau.trim());
    s.setFiliere(filiere == null || filiere.isBlank() ? "ISIL" : filiere.trim());

    dao.update(s);
    }

    public int countStudents() {
        return dao.count();
    }
}