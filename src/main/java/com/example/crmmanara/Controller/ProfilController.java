package com.example.crmmanara.Controller;

import com.example.crmmanara.Service.EmailService;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.Utilisateur;
import com.example.crmmanara.repo.ParentRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class ProfilController {

    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private EmailService emailService;

    // AFFICHER LA PAGE DU PROFIL
    @GetMapping("/afficher-compte")
    public String afficherProfil(HttpSession session, Model model) {
        Utilisateur userSession = (Utilisateur) session.getAttribute("user");

        if (userSession == null) {
            return "redirect:/connexion";
        }

        Optional<Parent> parentOpt = parentRepository.findById(userSession.getId());

        if (parentOpt.isPresent()) {
            model.addAttribute("parent", parentOpt.get());
        }

        return "profilParent";
    }

    // METTRE À JOUR LE PROFIL (AVEC SÉCURITÉ MOT DE PASSE)
    @PostMapping("/profil/modifier")
    public String modifierProfil(
            @RequestParam("prenom") String prenom,
            @RequestParam("nom") String nom,
            @RequestParam("telephone") String telephone,
            @RequestParam("adresse") String adresse,
            @RequestParam("motDePasseConfirm") String motDePasseConfirm, // <-- L'ajout est ici !
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Utilisateur userSession = (Utilisateur) session.getAttribute("user");
        if (userSession == null) return "redirect:/connexion";

        if (!motDePasseConfirm.equals(userSession.getPassword())) {
            redirectAttributes.addFlashAttribute("erreurMdp", "Mot de passe incorrect. Les modifications ont été annulées pour votre sécurité.");
            return "redirect:/afficher-compte";
        }


        Optional<Parent> parentOpt = parentRepository.findById(userSession.getId());

        if (parentOpt.isPresent()) {
            Parent parent = parentOpt.get();
            Utilisateur utilisateur = parent.getUtilisateur();

            utilisateur.setPrenom(prenom);
            utilisateur.setNom(nom);

            parent.setTelephone(telephone);
            parent.setAdresse(adresse);

            parentRepository.save(parent);

            session.setAttribute("user", utilisateur);

            redirectAttributes.addFlashAttribute("messageSucces", "Votre profil a été mis à jour avec succès !");
            emailService.envoyerConfirmationModificationParent(utilisateur.getEmail(), utilisateur.getPrenom());
        }


        return "redirect:/afficher-compte";

    }
}