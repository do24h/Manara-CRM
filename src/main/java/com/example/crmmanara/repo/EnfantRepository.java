package com.example.crmmanara.repo;

import com.example.crmmanara.model.Enfant;
import com.example.crmmanara.model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EnfantRepository extends JpaRepository<Enfant, Long> {
    List<Enfant> findByParent(Parent parentId);
}
