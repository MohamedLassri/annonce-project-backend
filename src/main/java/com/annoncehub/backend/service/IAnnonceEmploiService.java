package com.annoncehub.backend.service;


import com.annoncehub.backend.dto.AnnonceEmploiDTO;

import java.util.List;
import java.util.Optional;

public interface IAnnonceEmploiService {
    // CREATE
    AnnonceEmploiDTO saveEmploi(AnnonceEmploiDTO dto);

    // READ
    List<AnnonceEmploiDTO> getAllEmplois();
    Optional<AnnonceEmploiDTO> getEmploiById(Long id);

    // UPDATE
    AnnonceEmploiDTO updateEmploi(Long id, AnnonceEmploiDTO dto);

    // DELETE
    void deleteEmploi(Long id);

    // RECHERCHE & FILTRES
    List<AnnonceEmploiDTO> findByEntreprise(String entreprise);
    List<AnnonceEmploiDTO> findByTypeOffre(String typeOffre);
    List<AnnonceEmploiDTO> findBySalaireMin(Double salaireMin);
}