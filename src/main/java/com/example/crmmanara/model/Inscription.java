package com.example.crmmanara.model;

import jakarta.persistence.*;

import java.util.Date;


@Entity
@Table(name="inscriptions")
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "enfant_id", nullable = false)
    private Enfant enfant;
    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;
    @Enumerated(EnumType.STRING)
    private StatusInscription statut; //StatusInscription.java
    @Column()
    private Date date_inscription;

    public Date getDate_inscription() {
        return date_inscription;
    }

    public void setDate_inscription(Date date_inscription) {
        this.date_inscription = date_inscription;
    }

    public StatusInscription getStatut() {
        return statut;
    }

    public void setStatut(StatusInscription statut) {
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public Enfant getEnfant() {
        return enfant;
    }

    public void setEnfant(Enfant enfant) {
        this.enfant = enfant;
    }



    public Inscription() {
    }

    public Inscription( Enfant enfant, Session session, StatusInscription statut, Date date_inscription) {
        this.enfant = enfant;
        this.session = session;
        this.statut = statut;
        this.date_inscription = date_inscription;
    }
}
