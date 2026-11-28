package com.example.crmmanara.Controller;

import com.example.crmmanara.model.Inscription;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.Utilisateur;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.crmmanara.Service.InscriptionService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.util.List;

@Controller
public class PlanningsController {
    @Autowired
    public InscriptionService inscriptionService;

    @GetMapping("/plannings")
    public String voirPlanning(HttpSession session, Model model) {
        Long parentId = 1L;

        List<Inscription> mesInscriptions = inscriptionService.trouverInscriptionsDuParent(parentId);

        model.addAttribute("inscriptions", mesInscriptions);
        return "plannings";
    }


}
