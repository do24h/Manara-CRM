package com.example.crmmanara.Service; // Attention: majuscule/minuscule au mot 'service' selon ton dossier

import com.example.crmmanara.model.Notification;
import com.example.crmmanara.model.Parent;
import com.example.crmmanara.repo.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public List<Notification> obtenirMessages(Parent parent) {
        return notificationRepository.trouverMessagesDuParent(parent);
    }
}
