package com.example.crmmanara.repo;

import com.example.crmmanara.model.Utilisateur;
import org.springframework.test.annotation.Rollback;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(false)
class UtilisateurRepositoryTest {
    @Autowired
    private UtilisateurRepository repo;

}