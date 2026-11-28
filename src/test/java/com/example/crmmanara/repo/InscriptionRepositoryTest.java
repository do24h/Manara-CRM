package com.example.crmmanara.repo;

import com.example.crmmanara.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.annotation.Rollback;
import java.time.LocalDate;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Rollback(false)
class InscriptionRepositoryTest {
    @Autowired
    private InscriptionRepository inscriptionRepository;
    @Autowired
    private EnfantRepository enfantRepository;
//    @Test
//    public void ajouterInscription(){
//        inscriptionRepository.save(new Inscription(
//                    new Enfant(
//                            new Parent("123 Rue","123-456-7890",
//                                    new Utilisateur(TypeCompte.Parent,"Robert","Loss","rloss@gmail.com","rloss123")),"Guy","Schneider", 12),
//                    new Session("B323",20,
//                    /*debut*/new Date(2026,2,20),
//                    /*fin*/new Date(2026,2,19),
//                    new Activite("Prog. Python","Bievenu a la programmation python, dans ce cours, vous apprendrez a coder en python objet orientee",20.00)
//                    ),
//                StatusInscription.ATTENTE,
//                new Date(2026,3,2)
//                )
//            );
//    }

    @Test
    public void changerStatusInscription(){
        inscriptionRepository.changerStatus(1,StatusInscription.REFUSEE);
    }

}