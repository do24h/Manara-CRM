package com.example.crmmanara.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="parents")
public class Parent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "L'adresse est obligatoire.")
    @Size(max = 255, message = "L'adresse est trop longue.")
    @Column()
    private String adresse;

    @NotBlank(message = "Le numéro de téléphone est obligatoire.")
    @Pattern(regexp = "^[0-9\\-\\+ \\(\\)]*$", message = "Le format du téléphone n'est pas valide.")
    @Size(min = 10, max = 20, message = "Le numéro de téléphone doit contenir entre 10 et 20 caractères.")
    @Column(length = 20)
    private String telephone;

    @OneToOne(cascade = CascadeType.ALL)
    @MapsId
    @JoinColumn(name = "utilisateur_id" , nullable = false)
    private Utilisateur utilisateur;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
    public Parent() {
    }

    public Parent(String adresse, String telephone, Utilisateur utilisateur) {
        this.adresse = adresse;
        this.telephone = telephone;
        this.utilisateur = utilisateur;
    }

}
