package com.example.crmmanara.Controller;

import com.example.crmmanara.model.Notification;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.Utilisateur;
import com.example.crmmanara.repo.ParentRepository;
import com.example.crmmanara.Service.NotificationService; // Ou Service.NotificationService selon ton import
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private ParentRepository parentRepository;

    @GetMapping("/mes-messages")
    public String afficherBoiteReception(HttpSession session, Model model) {
        Utilisateur userSession = (Utilisateur) session.getAttribute("user");
        if (userSession == null) {
            return "redirect:/connexion";
        }

        Optional<Parent> parentOpt = parentRepository.findById(userSession.getId());

        if (parentOpt.isPresent()) {
            Parent parentConnecte = parentOpt.get();

            List<Notification> listeMessages = notificationService.obtenirMessages(parentConnecte);
            model.addAttribute("messages", listeMessages);
        }

        return "notifications";
    }
}