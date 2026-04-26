package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.AnnonceMultimedia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnonceMultimediaRepository extends JpaRepository<AnnonceMultimedia, Long> {
    List<AnnonceMultimedia> findByTypeAppareil(String typeAppareil);
    List<AnnonceMultimedia> findByEtat(String etat);
    List<AnnonceMultimedia> findByGarantie(Boolean garantie);
}
