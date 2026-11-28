package com.example.crmmanara.Service;

import com.example.crmmanara.model.Incident;
import com.example.crmmanara.repo.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedList;
import java.util.List;

@Service
@Transactional
public class IncidentService {
    @Autowired
    private IncidentRepository repo;

    public Incident chercherRecentIncident(){
       Incident recent = repo.findRecentIncident();
       return recent;
    }

    public List<Incident> findAllIncidents(){
        return repo.findAll();
    }

}
