package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.AnnonceAuto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnonceAutoRepository extends JpaRepository<AnnonceAuto, Long> {
    // Exemple : Filtrer par marque
    List<AnnonceAuto> findByMarque(String marque);
}
