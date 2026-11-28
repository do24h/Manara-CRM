package com.example.crmmanara.Service;

import com.example.crmmanara.model.Utilisateur;
import com.example.crmmanara.repo.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.KeyStore;

/*
* Doha hajji
* pour acceder a la table utilisateur
* appelle le UtilisateurRepository*/
@Service
public class UtilisateurService {
    @Autowired
    private UtilisateurRepository repo;

    //Vérifie les identifiants de l'utilisateur pour la connexion
    public Utilisateur login(String email, String mdp){
        return repo.findByEmailAndPassword(email, mdp);
    }
}
