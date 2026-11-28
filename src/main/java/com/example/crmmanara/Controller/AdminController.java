package com.example.crmmanara.Controller;

import com.example.crmmanara.model.StatusInscription;
import com.example.crmmanara.Service.IncidentService;
import com.example.crmmanara.Service.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AdminController {
    //Services ici
    @Autowired
    public IncidentService incidentService;
    @Autowired
    public InscriptionService inscriptionService;

    @GetMapping("/admin/incident")
    public String pageIncidents(Model model){
        model.addAttribute("listeIncidents",incidentService.findAllIncidents());
        return "incidents";
    }
    @GetMapping("/admin/inscriptions")
    public String pageInscriptions(Model model){
        model.addAttribute("listeInscriptions",inscriptionService.findAllInscriptions());
        return "admin-inscription";
    }
    @GetMapping("/status/accepter/{id}")
    public String accepterInscription(@PathVariable int id, RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("message_accepted", "Utilisateur accepté avec success");
        inscriptionService.changerStatus(id, StatusInscription.ACCEPTEE);
        return "redirect:/admin/inscriptions";
    }

    @GetMapping("/status/refuser/{id}")
    public String refuserInscription(@PathVariable int id, RedirectAttributes redirectAttributes){
        redirectAttributes.addFlashAttribute("message_refused", "Utilisateur refusé avec success");
        inscriptionService.changerStatus(id, StatusInscription.REFUSEE);
        return "redirect:/admin/inscriptions";
    }
    @GetMapping("/liste/sessions/{id}")
    public String listeInscriptions(@PathVariable int id,Model model){
        model.addAttribute("listeAccepted", inscriptionService.findAllInscriptionsByAccepted(id));
        model.addAttribute("listeRefused", inscriptionService.findAllInscriptionsByRefused(id));
        return "liste_sessions";
    }

    @GetMapping("/admin/message")
    public String pageMessages(){
        return "message_parents";
    }

    @PostMapping("/send/notification")
    public String envoyerNotification(){
        return "message_parents";
    }


    @GetMapping("/admin/sessions")
    public String pageSessions(){
        return "sessions";
    }
    @GetMapping("/admin/activites")
    public String pageActivites(){
        return "activites";
    }
    @GetMapping("/admin/settings")
    public String pageSettings(){
        return "settings";
    }


}
