package com.example.crmmanara.repo;

import com.example.crmmanara.model.Administrateur;
import com.example.crmmanara.model.TypeCompte;
import com.example.crmmanara.model.Utilisateur;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;



import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(false)
class AdministrateurRepositoryTest {
    @Autowired
    private AdministrateurRepository repo;

    @Test
    public void ajouterAdministrateur() {
        repo.save(new Administrateur( new Utilisateur( TypeCompte.Admin,"John","Schulz","jschulz@gmail.com","jschulz123")));
    }
}