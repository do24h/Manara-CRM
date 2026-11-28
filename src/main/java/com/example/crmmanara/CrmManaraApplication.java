package com.example.crmmanara;

import com.example.crmmanara.model.TypeCompte;
import com.example.crmmanara.model.Utilisateur;
import com.example.crmmanara.repo.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CrmManaraApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrmManaraApplication.class, args);
    }

}
