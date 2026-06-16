package com.example.model;

import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "prenom", nullable = false, length = 100)
    private String prenom;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "age", nullable = false)
    private int age;

    @Column(name = "niveau", nullable = false, length = 50)
    private String niveau;

    @Column(name = "filiere", nullable = false, length = 100)
    private String filiere;

    // Constructeur vide obligatoire pour Hibernate
    public Student() {}

    public Student(int id, String nom, String prenom,
                   String email, int age, String niveau, String filiere) {
        this.id      = id;
        this.nom     = nom;
        this.prenom  = prenom;
        this.email   = email;
        this.age     = age;
        this.niveau  = niveau;
        this.filiere = filiere;
    }

    // Getters
    public int    getId()      { return id; }
    public String getNom()     { return nom; }
    public String getPrenom()  { return prenom; }
    public String getEmail()   { return email; }
    public int    getAge()     { return age; }
    public String getNiveau()  { return niveau; }
    public String getFiliere() { return filiere; }

    // Setters
    public void setId(int id)              { this.id = id; }
    public void setNom(String nom)         { this.nom = nom; }
    public void setPrenom(String prenom)   { this.prenom = prenom; }
    public void setEmail(String email)     { this.email = email; }
    public void setAge(int age)            { this.age = age; }
    public void setNiveau(String niveau)   { this.niveau = niveau; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
}