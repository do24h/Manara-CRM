package com.example.crmmanara.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(name="enfants")
public class Enfant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "parent_id", nullable = true)
    private Parent parent;

    @NotBlank(message = "Le prénom est obligatoire.")
    @Size(min = 2, max = 100, message = "Le prénom doit faire entre 2 et 100 caractères.")
    @Column(length = 100, nullable = false)
    private String prenom;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 2, max = 100, message = "Le nom doit faire entre 2 et 100 caractères.")
    @Column(length = 100, nullable = false)
    private String nom;

    @Transient
    private int age;

    @NotBlank(message = "La date de naissance est obligatoire.")
    @Column
    private String dateNaissance;

    @Size(max = 5, message = "Le groupe sanguin est trop long.")
    @Column(length = 5)
    private String groupeSanguin;

    @Size(max = 5, message = "Le rhésus est trop long.")
    @Column(length = 5)
    private String rh;

    @Column
    private String personneUrgence;

    @Pattern(regexp = "^$|^[0-9\\-\\+ \\(\\)]*$", message = "Le format du téléphone n'est pas valide.")
    @Size(max = 20, message = "Le numéro de téléphone est trop long.")
    @Column
    private String telephoneUrgence;

    @Column
    private String allergies;

    @Column
    private String conditionsChroniques;

    @Column
    private String autreCondition;

    // --- CONSTRUCTEURS ---
    public Enfant() {
    }

    public Enfant(Parent parent, String prenom, String nom, int age) {
        this.parent = parent;
        this.prenom = prenom;
        this.nom = nom;
        this.age = age;
    }

    // --- GETTERS ET SETTERS ORIGINAUX ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getAge() {
        if (this.dateNaissance != null && !this.dateNaissance.isEmpty()) {
            try {
                LocalDate naissance = LocalDate.parse(this.dateNaissance);
                return Period.between(naissance, LocalDate.now()).getYears();
            } catch (Exception e) {
                return 0;
            }
        }
        return 0;
    }

    // GETTERS ET SETTERS
    public void setAge(int age) { this.age = age; }
    public Parent getParent() { return parent; }
    public void setParent(Parent parentId) { this.parent = parentId; }

    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }

    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) { this.groupeSanguin = groupeSanguin; }

    public String getRh() { return rh; }
    public void setRh(String rh) { this.rh = rh; }

    public String getPersonneUrgence() { return personneUrgence; }
    public void setPersonneUrgence(String personneUrgence) { this.personneUrgence = personneUrgence; }

    public String getTelephoneUrgence() { return telephoneUrgence; }
    public void setTelephoneUrgence(String telephoneUrgence) { this.telephoneUrgence = telephoneUrgence; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getConditionsChroniques() { return conditionsChroniques; }
    public void setConditionsChroniques(String conditionsChroniques) { this.conditionsChroniques = conditionsChroniques; }

    public String getAutreCondition() { return autreCondition; }
    public void setAutreCondition(String autreCondition) { this.autreCondition = autreCondition; }
}