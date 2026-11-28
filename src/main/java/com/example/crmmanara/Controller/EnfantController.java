package com.example.crmmanara.Controller;

import com.example.crmmanara.model.Enfant;
import com.example.crmmanara.model.Inscription;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.Utilisateur;
import com.example.crmmanara.repo.EnfantRepository;
import com.example.crmmanara.repo.InscriptionRepository;
import com.example.crmmanara.repo.ParentRepository;
import com.example.crmmanara.Service.EmailService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class EnfantController {

    @Autowired
    private EnfantRepository enfantRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private EmailService emailService;

    @GetMapping("/profil-enfants")
    public String pageEnfants(){
        return "pageEnfants";
    }

    @GetMapping("/enfant-form")
    public String pageEnfantForm(){
        return "pageEnfantForm";
    }

    // AFFICHER LA LISTE DE SES PROPRES ENFANTS UNIQUEMENT
    @GetMapping("/comptes-enfants")
    public String afficherListeEnfants(Model model, HttpSession session) {
        Utilisateur userConnecte = (Utilisateur) session.getAttribute("user");

        if (userConnecte != null) {
            Parent parentConnecte = parentRepository.findById(userConnecte.getId()).orElse(null);

            if (parentConnecte != null) {
                List<Enfant> listeEnfants = enfantRepository.findByParent(parentConnecte);
                model.addAttribute("enfants", listeEnfants);
                return "pageEnfants";
            }
        }
        return "redirect:/connexion";
    }

    // AFFICHER LA FICHE MÉDICALE
    @GetMapping("/fiche-medicale/{id}")
    public String afficherFicheMedicale(@PathVariable("id") Long id, Model model) {
        Enfant enfant = enfantRepository.findById(id).orElse(null);
        if (enfant == null) {
            return "redirect:/comptes-enfants";
        }
        model.addAttribute("enfant", enfant);
        return "ficheMed";
    }

    // AFFICHER LE FORMULAIRE D'AJOUT
    @GetMapping("/enfant/nouveau")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("enfant", new Enfant());
        return "formAjoutKid";
    }

    // SAUVEGARDER UN NOUVEL ENFANT
    @PostMapping("/enfant/ajouter")
    public String sauvegarderNouvelEnfant(
            @Valid @ModelAttribute("enfant") Enfant enfantFormulaire,
            BindingResult bindingResult,
            Model model,
            HttpSession session) {

        if (bindingResult.hasErrors()) {
            StringBuilder messageErreur = new StringBuilder("Impossible de sauvegarder. Veuillez corriger :\n");

            bindingResult.getFieldErrors().forEach(error ->
                    messageErreur.append("- ").append(error.getDefaultMessage()).append("\n")
            );

            model.addAttribute("popupErreur", messageErreur.toString());

            return "formAjoutKid";
        }

        Utilisateur userConnecte = (Utilisateur) session.getAttribute("user");
        if (userConnecte != null) {
            Parent parentConnecte = parentRepository.findById(userConnecte.getId()).orElse(null);
            if (parentConnecte != null) {
                enfantFormulaire.setParent(parentConnecte);
                enfantRepository.save(enfantFormulaire);
            }
        } else {
            return "redirect:/connexion";
        }

        emailService.envoyerConfirmationAjout(userConnecte.getEmail(), enfantFormulaire.getPrenom());

        return "redirect:/comptes-enfants";
    }

    // AFFICHER LE FORMULAIRE DE MODIFICATION
    @GetMapping("/modifier-enfant/{id}")
    public String afficherFormulaireModification(@PathVariable("id") Long id, Model model) {
        Optional<Enfant> enfantExistant = enfantRepository.findById(id);

        if (enfantExistant.isPresent()) {
            model.addAttribute("enfant", enfantExistant.get());
            return "formModifierKid";
        } else {
            return "redirect:/comptes-enfants";
        }

    }

    // SAUVEGARDER LA MODIFICATION (AVEC SÉCURITÉ ET POP-UP)
    @PostMapping("/enfant/modifier")
    public String sauvegarderModificationEnfant(
            @Valid @ModelAttribute("enfant") Enfant enfantFormulaire,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            StringBuilder messageErreur = new StringBuilder("Impossible de modifier. Veuillez corriger :\n");

            bindingResult.getFieldErrors().forEach(error ->
                    messageErreur.append("- ").append(error.getDefaultMessage()).append("\n")
            );

            model.addAttribute("popupErreur", messageErreur.toString());

            return "formModifierKid";
        }

        Enfant enfantExistant = enfantRepository.findById(enfantFormulaire.getId()).orElse(null);

        if (enfantExistant != null) {
            enfantFormulaire.setParent(enfantExistant.getParent());
            enfantRepository.save(enfantFormulaire);
        }
        String emailParent = enfantExistant.getParent().getUtilisateur().getEmail();
        emailService.envoyerConfirmationModification(emailParent, enfantFormulaire.getPrenom());
        return "redirect:/comptes-enfants";
    }

    // SUPPRIMER UN ENFANT
    @GetMapping("/supprimer-enfant/{id}")
    public String supprimerEnfant(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            // On essaie de supprimer l'enfant
            enfantRepository.deleteById(id);

        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("erreurSuppression", "Impossible de supprimer ce profil : cet enfant est déjà inscrit à des activités ou possède un historique au centre.");
        }

        return "redirect:/comptes-enfants";
    }

    @GetMapping("/historique-transactions")
    public String afficherHistorique(Model model, HttpSession session) {
        Utilisateur userConnecte = (Utilisateur) session.getAttribute("user");

        if (userConnecte != null) {
            Parent parentConnecte = parentRepository.findById(userConnecte.getId()).orElse(null);

            if (parentConnecte != null) {
                List<Enfant> listeEnfants = enfantRepository.findByParent(parentConnecte);

                if (!listeEnfants.isEmpty()) {
                    List<Inscription> historique = inscriptionRepository.trouverHistoriqueTransactions(listeEnfants);
                    model.addAttribute("transactions", historique);
                }

                return "historiqueTransactions";
            }
        }
        return "redirect:/connexion";
    }

    @DeleteMapping("/api/enfants/{id}")
    @ResponseBody
    public ResponseEntity<?> supprimerEnfantAjax(@PathVariable Long id) {
        try {
            if (!enfantRepository.existsById(id)) {
                return ResponseEntity.status(404).body("Enfant non trouvé");
            }

            enfantRepository.deleteById(id);

            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(400).body("Impossible de supprimer : l'enfant est lié à des données actives.");
        }
    }
}