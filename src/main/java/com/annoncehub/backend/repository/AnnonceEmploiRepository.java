package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.AnnonceEmploi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnonceEmploiRepository extends JpaRepository<AnnonceEmploi, Long> {
    List<AnnonceEmploi> findByEntrepriseContainingIgnoreCase(String entreprise);
    List<AnnonceEmploi> findByTypeOffre(String typeOffre);
}