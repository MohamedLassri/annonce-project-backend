package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.AnnonceMultiservice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnonceMultiserviceRepository extends JpaRepository<AnnonceMultiservice, Long> {
    List<AnnonceMultiservice> findByTypeService(String typeService);

    List<AnnonceMultiservice> findByVilleContainingIgnoreCase(String ville);
}