package com.example.crmmanara.repo;

import com.example.crmmanara.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(false)
class IncidentRepositoryTest {
    @Autowired
    private IncidentRepository repo;

    @Test
    public void  ajouterAccident(){
        //repo.save(new Incident(new Enfant(new Parent("123 Rue","123-456-7890",new Utilisateur(TypeCompte.Parent,"Bob","Ross","bross@gmail.com","bross123")),"Jean","Harold", 10),"l'enfant a battu quelqu'un",new Date(2026,2,20)));
        repo.save(new Incident(new Enfant(new Parent("123 Rue","123-456-7890",new Utilisateur(TypeCompte.Parent,"Robert","Loss","rloss@gmail.com","rloss123")),"Guy","Schneider", 12),"l'enfant est tombe",new Date(2026,2,15)));

    }

    @Test
    public void  afficherRecentAccident(){
        System.out.println(repo.findRecentIncident().toString());
    }
}