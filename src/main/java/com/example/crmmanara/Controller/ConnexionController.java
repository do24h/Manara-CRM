package com.example.crmmanara.Controller;

import com.example.crmmanara.model.TypeCompte;
import com.example.crmmanara.repo.UtilisateurRepository;
import com.example.crmmanara.Service.IncidentService;
import com.example.crmmanara.Service.InscriptionService;
import com.example.crmmanara.Service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import com.example.crmmanara.model.Utilisateur;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/*
* Doha hajji
*/
@Controller
public class ConnexionController {
    @Autowired
    private UtilisateurRepository utilisateurRepo;
    @Autowired
    private IncidentService incidentService;
    @Autowired
    private UtilisateurService service;
    @Autowired
    public InscriptionService inscriptionService;


    @GetMapping("/connexion")
    public String afficherConnexion() {

        return "connexion";

    }
    @PostMapping("/connexion")
    public String login(@RequestParam String email,
                        @RequestParam String mdp,
                        HttpSession session,
                        Model model,
                        RedirectAttributes redirectAttributes) {

            //test
            System.out.println("Email tapé : [" + email + "]");
            System.out.println("Mot de passe tapé : [" + mdp + "]");
            System.out.println("--- TEST DE LECTURE BD ---");
            java.util.List<Utilisateur> tousLesUsers = utilisateurRepo.findAll();
            System.out.println("Spring Boot a trouvé " + tousLesUsers.size() + " utilisateurs dans sa table.");

            for(Utilisateur u : tousLesUsers) {
                System.out.println("Il voit : " + u.getEmail() + " | Mdp : " + u.getPassword()); // ou u.getPassword() selon ta classe
            }
            System.out.println("--------------------------");
            //pour verifier si l'utilisateur existe dans la base de donnes
            Utilisateur user = service.login(email, mdp);

            if(user == null){//le message d'erreur
                model.addAttribute("erreur", "Email ou mot de passe incorrect");
                return "connexion";
            }

            session.setAttribute("user", user);
            //si l'admin se connecte il faut metre ici la page admin
            if(user.getType_compte().equals(TypeCompte.Admin)){
                model.addAttribute("type",TypeCompte.Admin);
                model.addAttribute("listeIncidents",incidentService.findAllIncidents());
                return "admin-dashboard";
            }
            //ici pour animateur
            if(user.getType_compte().equals(TypeCompte.Animateur)){
                model.addAttribute("type",TypeCompte.Animateur);
                return "redirect:/connexion";
            }

            if(user.getType_compte().equals(TypeCompte.Parent)){
                redirectAttributes.addFlashAttribute("bonjourParent", "Bonjour parent");
                model.addAttribute("type",TypeCompte.Parent);
                return "redirect:/";
            }

//sinon s'il est parent
        return "redirect:/";


    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}
