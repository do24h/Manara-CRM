package com.example.crmmanara.repo;

import com.example.crmmanara.model.Notification;
import com.example.crmmanara.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {

    @Query("SELECT n FROM Notification n WHERE n.parent_id = :parent ORDER BY n.date_envoi DESC")
    List<Notification> trouverMessagesDuParent(@Param("parent") Parent parent);
}