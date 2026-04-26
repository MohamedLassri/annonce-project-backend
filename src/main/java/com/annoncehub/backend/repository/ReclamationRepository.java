package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
    List<Reclamation> findByUserId(Long userId); // Pour voir ses propres réclamations
    long countByStatut(String statut);
}