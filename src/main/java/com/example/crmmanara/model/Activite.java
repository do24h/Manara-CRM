package com.example.crmmanara.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="activites")
public class Activite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom de l'activité est obligatoire.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nom;

    @NotBlank(message = "La description est obligatoire.")
    @Column(nullable = false, length = 65535)
    private String description;

    // --- VALIDATION D'INTERVALLE NUMÉRIQUE ---
    @Min(value = 0, message = "Le tarif ne peut pas être un nombre négatif.")
    @Column(nullable = false)
    private double tarif;

    @Column
    private String salle;

    @Column
    private String dateDebut;

    @Column
    private String dateFin;

    @Column
    private String animateur;

//    @Min(value = 1, message = "La capacité doit être d'au moins 1 enfant.")
//    @Max(value = 100, message = "La capacité maximale autorisée est de 100 enfants.")
//    @Column
//    private Integer capacite;

//    @Min(value = 0, message = "Le nombre de places restantes ne peut pas être négatif.")
//    @Column
//    private Integer placesRestantes;

    // --- CONSTRUCTEURS ---
    public Activite() {
    }

    public Activite(String nom, String description, double tarif, String salle, String dateDebut, String dateFin, String animateur, int capacite, int placesRestantes) {
        this.nom = nom;
        this.description = description;
        this.tarif = tarif;
        this.salle = salle;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.animateur = animateur;
        //this.capacite = capacite;
        //this.placesRestantes = placesRestantes;
    }

    // --- GETTERS ET SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public String getSalle() { return salle; }
    public void setSalle(String salle) { this.salle = salle; }

    public String getDateDebut() { return dateDebut; }
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }

    public String getDateFin() { return dateFin; }
    public void setDateFin(String dateFin) { this.dateFin = dateFin; }

    public String getAnimateur() { return animateur; }
    public void setAnimateur(String animateur) { this.animateur = animateur; }

//    public Integer getCapacite() { return capacite; }
//    public void setCapacite(Integer capacite) { this.capacite = capacite; }
//
//    public Integer getPlacesRestantes() { return placesRestantes; }
//    public void setPlacesRestantes(Integer placesRestantes) { this.placesRestantes = placesRestantes; }
}