package com.example.crmmanara.model;

import jakarta.persistence.*;


import java.util.Date;
import java.util.List;

@Entity
@Table(name="sessions")
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "activite_id_id" , nullable = false)
    private Activite activite;
    @Column(nullable = false)
    private Date dateDebut;
    @Column(nullable = false)
    private Date dateFin;
    @Column(nullable = false)
    private int capacite;
    @Column(nullable = false, length = 50)
    private String salle;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Animateur> animateur;

    private Integer placesRestantes;


    public List<Animateur> getAnimateur() {
        return animateur;
    }

    public void setAnimateur(List<Animateur> animateur) {
        this.animateur = animateur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public Activite getActivite() {
        return activite;
    }

    public void setActivite(Activite activite_id) {
        this.activite = activite_id;
    }

    public Integer getPlacesRestantes() {
        return placesRestantes;
    }

    public void setPlacesRestantes(Integer placesRestantes) {
        this.placesRestantes = placesRestantes;
    }

    public Session() {
    }

    public Session(String salle, int capacite, Date date_fin, Date date_debut, Activite activite_id, List<Animateur> animateur) {
        this.salle = salle;
        this.capacite = capacite;
        this.dateFin = date_fin;
        this.dateDebut = date_debut;
        this.activite = activite_id;
        this.animateur = animateur;
    }
}
