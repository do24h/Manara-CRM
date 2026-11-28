package com.example.crmmanara.repo;

import com.example.crmmanara.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    List<Inscription> findByEnfantId(Long enfantId);

    List<Inscription> findByEnfantIdOrderBySessionDateDebutAsc(Long enfantId);

    //Pour éviter que le même enfant s'inscrit 949743 fois au même cours
    boolean existsByEnfantAndSession(Enfant enfant, Session session);

    @Query("SELECT i FROM Inscription i WHERE i.enfant.parent.id = :parentId ORDER BY i.session.dateDebut ASC")
    List<Inscription> findToutesInscriptionsDuParent(@Param("parentId") Long parentId);

    @Query("SELECT i FROM Inscription i WHERE i.enfant IN :liste")
    List<Inscription> trouverHistoriqueTransactions(@Param("liste") List<Enfant> liste);

    @Modifying
    @Query("UPDATE Inscription i SET i.statut = :status WHERE i.id = :id ")
    void changerStatus(@Param("id") int id, @Param("status") StatusInscription status);

    @Query("SELECT i FROM Inscription i WHERE i.enfant.parent.id = :parentId")
    List<Inscription> findAllInscriptionsByParent_Id(Parent parentId);
    //meme chose, separer pour etre lisible
    @Query("SELECT i FROM Inscription i WHERE i.session.id = :sessionId AND i.statut = :statut")
    List<Inscription> findAcceptedBySession(@Param("sessionId") int sessionId, @Param("statut") StatusInscription statut);

    @Query("SELECT i FROM Inscription i WHERE i.session.id = :sessionId AND i.statut = :statut")
    List<Inscription> findRefusedBySession(@Param("sessionId") int sessionId, @Param("statut") StatusInscription statut);


}
