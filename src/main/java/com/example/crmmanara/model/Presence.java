package com.example.crmmanara.model;

import jakarta.persistence.*;


import java.util.Date;

@Entity
@Table(name="presences")
public class Presence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "enfant_id", nullable = false)
    private Enfant enfant;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "session_id", nullable = false)
    private Session session;
    @Column()
    private Date date_session;
    @Column()
    private boolean est_present;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDate_session() {
        return date_session;
    }

    public void setDate_session(Date date_session) {
        this.date_session = date_session;
    }

    public boolean isEst_present() {
        return est_present;
    }

    public void setEst_present(boolean est_present) {
        this.est_present = est_present;
    }

    public Session getsession() {
        return session;
    }

    public void setsession(Session session) {
        this.session = session;
    }

    public Enfant getenfant() {
        return enfant;
    }

    public void setenfant(Enfant enfant) {
        this.enfant = enfant;
    }

    public Presence() {
    }

    public Presence(int id, Enfant enfant, Session session, Date date_session, boolean est_present) {
        this.id = id;
        this.enfant = enfant;
        this.session = session;
        this.date_session = date_session;
        this.est_present = est_present;
    }
}
