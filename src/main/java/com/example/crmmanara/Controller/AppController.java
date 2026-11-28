package com.example.crmmanara.Controller;


import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.TypeCompte;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import com.example.crmmanara.model.Utilisateur;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.crmmanara.Service.InscriptionService;
import org.springframework.web.bind.annotation.SessionAttribute;

/*
Doha hajji
* gere l'affichage de la page d'accueil
* */
@Controller
public class AppController {
    @Autowired
    private  InscriptionService inscriptionService;
    @GetMapping("/")
    public String accueil(HttpSession session, Model model) {
        Utilisateur user = (Utilisateur) session.getAttribute("user");//recuperation de l'utiliseteur connecte
        model.addAttribute("user", user);
        //if(model.addAttribute("type", user.getType_compte()) != null);
        return "accueil";
    }
    @GetMapping("/inscriptions")
    public String inscriptions(@SessionAttribute Parent user,Model model) {
        model.addAttribute("listeInscription",inscriptionService.findAllInscriptionsByParent(user));
        return "inscriptions";
    }
}
