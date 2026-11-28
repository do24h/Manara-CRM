package com.example.crmmanara.repo;

import com.example.crmmanara.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface IncidentRepository extends JpaRepository<Incident, Integer> {
    @Query("SELECT i FROM Incident i ORDER BY i.dateIncident DESC LIMIT 1")
    public Incident findRecentIncident();

}
