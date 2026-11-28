package com.example.crmmanara.Controller;

import com.example.crmmanara.Service.EmailService;
import com.example.crmmanara.model.*;
import com.example.crmmanara.repo.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class ActiviteController {

    @Autowired
    private ActiviteRepository activiteRepository;

    @Autowired
    private EnfantRepository enfantRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private SessionRepository sessionRepository;

    //SERVICE DE COURRIEL
    @Autowired
    private EmailService emailService;

    //AFFICHER LA LISTE DES ACTIVITÉS
    @GetMapping("/activites")
    public String listerActivites(Model model) {
        List<Session> listeSessions = sessionRepository.findAll();
        model.addAttribute("sessions", listeSessions);
        return "inscriptionActivite";
    }

    @GetMapping("/activite/inscription/{id}")
    public String afficherPageInscription(@PathVariable("id") Long activiteId,
                                          @RequestParam("sessionId") Long sessionId, // On récupère le sessionId ici
                                          Model model, HttpSession session) {
        Utilisateur userConnecte = (Utilisateur) session.getAttribute("user");
        if (userConnecte == null) return "redirect:/connexion";

        Optional<Activite> activiteChoisie = activiteRepository.findById(activiteId);
        Optional<Session> sessionChoisie = sessionRepository.findById(Math.toIntExact(sessionId)); // On cherche la session
        Optional<Parent> parentOpt = parentRepository.findById(userConnecte.getId());

        if (activiteChoisie.isPresent() && sessionChoisie.isPresent() && parentOpt.isPresent()) {
            model.addAttribute("activite", activiteChoisie.get());
            model.addAttribute("sessionChoisie", sessionChoisie.get()); // On l'envoie au HTML !
            model.addAttribute("enfants", enfantRepository.findByParent(parentOpt.get()));

            return "FormInscriptionActivite";
        }
        return "redirect:/activites";
    }

    @PostMapping("/activite/inscription/valider")
    public String validerInscription(
            @RequestParam("activiteId") Long activiteId,
            @RequestParam("sessionId") Long sessionId, // <-- Idéalement, ton HTML devrait envoyer ça !
            @RequestParam("enfantId") Long enfantId,
            HttpSession sessionUser,
            Model model) {

        Utilisateur userConnecte = (Utilisateur) sessionUser.getAttribute("user");
        Optional<Enfant> enfantOpt = enfantRepository.findById(enfantId);
        Optional<Activite> activiteOpt = activiteRepository.findById(activiteId);
        Optional<Session> sessionOpt = sessionRepository.findById(Math.toIntExact(sessionId));

        if (userConnecte != null && enfantOpt.isPresent() && activiteOpt.isPresent() && sessionOpt.isPresent()) {

            Enfant enfant = enfantOpt.get();
            Activite activite = activiteOpt.get();
            Session sessionActivite = sessionOpt.get();

            //Éviter les doublons
            boolean dejaInscrit = inscriptionRepository.existsByEnfantAndSession(enfant, sessionActivite);

            if (dejaInscrit) {
                model.addAttribute("erreurDoublon", "Attention : " + enfant.getPrenom() + " est déjà inscrit à cette session !");
                model.addAttribute("activite", activite);
                model.addAttribute("sessionChoisie", sessionActivite);

                Optional<Parent> parentOpt = parentRepository.findById(userConnecte.getId());
                parentOpt.ifPresent(parent -> model.addAttribute("enfants", enfantRepository.findByParent(parent)));

                return "FormInscriptionActivite";
            }

            java.util.Date dateDuJour = new java.util.Date();
            Integer places = sessionActivite.getPlacesRestantes();
            int placesRestantes = (places != null) ? places : 0;

            if (placesRestantes > 0) {

                Inscription nouvelleInscription = new Inscription(enfant, sessionActivite, StatusInscription.ACCEPTEE, dateDuJour);
                inscriptionRepository.save(nouvelleInscription);
                sessionActivite.setPlacesRestantes(placesRestantes - 1);
                sessionRepository.save(sessionActivite);

                // Courriel de confirmation
                emailService.envoyerConfirmationInscription(userConnecte.getEmail(), enfant.getPrenom(), activite.getNom());

            } else {
                Inscription nouvelleInscription = new Inscription(enfant, sessionActivite, StatusInscription.ATTENTE, dateDuJour);
                inscriptionRepository.save(nouvelleInscription);

                // Courriel de confirmation
                emailService.envoyerConfirmationListeAttente(userConnecte.getEmail(), enfant.getPrenom(), activite.getNom());
            }
        }

        return "redirect:/activites";
    }
}