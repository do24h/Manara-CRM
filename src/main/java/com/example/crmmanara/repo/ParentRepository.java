package com.example.crmmanara.repo;

import com.example.crmmanara.model.Parent;
import com.example.crmmanara.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface ParentRepository extends JpaRepository<Parent, Integer> {
    @Query("SELECT COUNT(n) > 0 FROM Parent n WHERE n.utilisateur.email = :email")
    boolean existsByEmail(@Param("email") String email);
}
