package com.example.crmmanara.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void envoyerConfirmationAjout(String emailParent, String nomEnfant) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailParent);
        message.setSubject("Bienvenue au Centre Manara !");
        message.setText("Bonjour,\n\nLe profil de " + nomEnfant + " a été créé avec succès.\n\nMerci !");

        mailSender.send(message);
    }

    // Modification d'un profil Enfant
    public void envoyerConfirmationModification(String emailDestinataire, String nomModifie) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailDestinataire);
        message.setSubject("Mise à jour de profil - Centre Manara");
        message.setText("Bonjour,\n\nNous vous confirmons que les informations du profil de " + nomModifie + " ont été mises à jour avec succès dans notre système.\n\nL'équipe Manara.");

        mailSender.send(message);
    }

    // Inscription à une activité
    public void envoyerConfirmationInscription(String emailDestinataire, String prenomEnfant, String nomActivite) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailDestinataire);
        message.setSubject("Confirmation d'inscription - " + nomActivite);
        message.setText("Bonjour,\n\nExcellente nouvelle ! " + prenomEnfant + " est maintenant officiellement inscrit(e) à l'activité : " + nomActivite + ".\n\nÀ très bientôt au Centre Manara !");

        mailSender.send(message);
    }

    // Modification du profil du parent
    public void envoyerConfirmationModificationParent(String emailDestinataire, String prenomParent) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailDestinataire);
        message.setSubject("Mise à jour de votre compte - Centre Manara");
        message.setText("Bonjour " + prenomParent + ",\n\nNous vous confirmons que les informations de votre profil personnel ont été mises à jour avec succès.\n\nSi vous n'êtes pas à l'origine de cette modification, veuillez nous contacter immédiatement.\n\nL'équipe Manara.");

        mailSender.send(message);
    }

    // ajout sur la liste d'attente
    public void envoyerConfirmationListeAttente(String emailDestinataire, String prenomEnfant, String nomActivite) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailDestinataire);
        message.setSubject("Liste d'attente - " + nomActivite);
        message.setText("Bonjour,\n\nNous vous confirmons que " + prenomEnfant + " a bien été ajouté(e) sur la liste d'attente pour l'activité : " + nomActivite + ".\n\nS'il y a un désistement et qu'une place se libère, nous vous contacterons immédiatement.\n\nL'équipe Manara.");

        mailSender.send(message);
    }

    // inscription refusée (par l'admin)
    public void envoyerNotificationRefus(String emailDestinataire, String prenomEnfant, String nomActivite) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("info@manara.qc.ca");
        message.setTo(emailDestinataire);
        message.setSubject("Mise à jour de votre inscription - " + nomActivite);
        message.setText("Bonjour,\n\nNous vous informons que la demande d'inscription de " + prenomEnfant + " à l'activité " + nomActivite + " a malheureusement dû être refusée.\n\nSi vous avez des questions ou si vous pensez qu'il s'agit d'une erreur, n'hésitez pas à nous contacter.\n\nL'équipe Manara.");

        mailSender.send(message);
    }
}