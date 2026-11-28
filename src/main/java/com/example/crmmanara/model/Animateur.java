package com.example.crmmanara.model;

import jakarta.persistence.*;



@Entity
@Table(name="animateurs")
public class Animateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Animateur() {
    }

    public Animateur(int id, Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
}
