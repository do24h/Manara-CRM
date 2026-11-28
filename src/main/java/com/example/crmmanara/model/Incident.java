package com.example.crmmanara.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.Date;

@Entity
@Table(name="incidents")
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "enfant_id", nullable = false)
    private Enfant enfant;
    @Column(length = 65535)
    private String description;
    @Column(name = "date_incident")
    private Date dateIncident;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate_incident() {

        return dateIncident;
    }

    public void setDate_incident(Date date_incident) {
        this.dateIncident = date_incident;
    }

    public Enfant getenfant() {
        return enfant;
    }

    public void setenfant(Enfant enfant) {
        this.enfant = enfant;
    }

    public Incident() {
    }

    public Incident(Enfant enfant, String description, Date date_incident) {
        this.enfant = enfant;
        this.description = description;
        this.dateIncident = date_incident;
    }

    @Override
    public String toString() {
        return "Enfant: " + enfant.getPrenom()+" "+enfant.getNom() + "\nDescription: " + description + "\nDate: " + dateIncident;
    }
}
