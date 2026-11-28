package com.example.crmmanara.Service;

import com.example.crmmanara.model.Inscription;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.StatusInscription;
import com.example.crmmanara.repo.InscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class InscriptionService {

    @Autowired
    public InscriptionRepository inscriptionRepository;

    public void changerStatus(int id, StatusInscription statusInscription) {
        inscriptionRepository.changerStatus(id, statusInscription);
    }

    public List<Inscription> findByEnfantId(Long enfantId) {
        return inscriptionRepository.findByEnfantId(enfantId);
    }


    public List<Inscription> findAllInscriptions(){
        return inscriptionRepository.findAll();
    }

    public List<Inscription> findAllInscriptionsByParent(@Param("parentId") Parent id){
        return inscriptionRepository.findAllInscriptionsByParent_Id(id);
    }
    //liste accepted
    //findAllById -> count() -> return List<Inscription> -> affichage frontend
    //liste d'attente
    // same thing but take the refused -> count() put in a "list"
    public List<Inscription> findAllInscriptionsByAccepted(int id){
        return inscriptionRepository.findAcceptedBySession(id, StatusInscription.ACCEPTEE);
    }
    public List<Inscription> findAllInscriptionsByRefused(int id){
        return inscriptionRepository.findRefusedBySession(id, StatusInscription.REFUSEE);
    }

    public List<Inscription> trouverInscriptionsDuParent(Long parentId) {
        return inscriptionRepository.findToutesInscriptionsDuParent(parentId);
    }


}
