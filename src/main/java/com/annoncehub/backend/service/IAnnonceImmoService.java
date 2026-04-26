package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceImmoDTO;

import java.util.List;
import java.util.Optional;

public interface IAnnonceImmoService {
    // CREATE
    AnnonceImmoDTO saveImmo(AnnonceImmoDTO dto);

    // READ
    List<AnnonceImmoDTO> getAllImmos();
    Optional<AnnonceImmoDTO> getImmoById(Long id);

    // UPDATE
    AnnonceImmoDTO updateImmo(Long id, AnnonceImmoDTO dto);

    // DELETE
    void deleteImmo(Long id);

    // RECHERCHE & FILTRES
    List<AnnonceImmoDTO> findByTypeTransaction(String type);
    List<AnnonceImmoDTO> findByVille(String ville);
    List<AnnonceImmoDTO> findBySurfaceMin(Double surface);
    List<AnnonceImmoDTO> findByNbChambres(Integer nb);
}
