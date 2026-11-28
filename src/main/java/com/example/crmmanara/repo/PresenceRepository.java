package com.example.crmmanara.repo;

import com.example.crmmanara.model.Presence;
import org.springframework.data.jpa.repository.JpaRepository;



public interface PresenceRepository extends JpaRepository<Presence, Integer> {
}
