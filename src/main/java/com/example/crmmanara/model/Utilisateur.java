package com.example.crmmanara.model;

import jakarta.persistence.*;

@Entity
@Table(name="utilisateurs")
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Enumerated(EnumType.STRING)
    @Column(name="type_compte", nullable = false)
    private TypeCompte type_compte;
    @Column(nullable=false,length=100)
    private String nom;
    @Column(nullable=false, length=100)
    private String prenom;
    @Column(unique=true, length=150,nullable=false)
    private String email;
    @Column(name = "mdp", nullable=false)
    private  String password;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public TypeCompte getType_compte() {
        return type_compte;
    }

    public void setType_compte(TypeCompte type) {
        this.type_compte = type;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Utilisateur() {
    }

    public Utilisateur( TypeCompte type, String nom, String prenom, String email, String password) {
        this.type_compte = type;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.password = password;
    }

}
