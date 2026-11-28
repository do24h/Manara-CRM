package com.example.crmmanara.model;

import jakarta.persistence.*;


import java.util.Date;

@Entity
@Table(name="notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "parent_id_utilisateur_id")
    private Parent parent_id;
    @Column(length = 65535)
    private String message;
    @Column()
    private Date date_envoi;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getDate_envoi() {
        return date_envoi;
    }

    public void setDate_envoi(Date date_envoi) {
        this.date_envoi = date_envoi;
    }

    public Parent getParent_id() {
        return parent_id;
    }

    public void setParent_id(Parent parent_id) {
        this.parent_id = parent_id;
    }

    public Notification() {
    }

    public Notification(int id, Parent parent_id, String message, Date date_envoi) {
        this.id = id;
        this.parent_id = parent_id;
        this.message = message;
        this.date_envoi = date_envoi;
    }

    /*
    * Future implémentation pour les messages
    *
    *   @Column(name = "est_lu")
        private boolean estLu = false; // Par défaut : message non lu

        // Getter et Setter
        public boolean isEstLu() { return estLu; }
        public void setEstLu(boolean estLu) { this.estLu = estLu; }
    *
    * */
}
