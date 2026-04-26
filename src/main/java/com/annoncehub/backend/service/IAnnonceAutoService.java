package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceAutoDTO;


import java.util.List;
import java.util.Optional;

public interface IAnnonceAutoService {
    // CREATE
    AnnonceAutoDTO saveAuto(AnnonceAutoDTO dto);

    // UPDATE
    AnnonceAutoDTO updateAuto(Long id, AnnonceAutoDTO dto);

    // READ
    List<AnnonceAutoDTO> getAllAutos();
    Optional<AnnonceAutoDTO> getAutoById(Long id);

    // DELETE
    void deleteAuto(Long id);

    // RECHERCHE
    List<AnnonceAutoDTO> searchByMarque(String marque);
    List<AnnonceAutoDTO> searchByPrixMax(Double prixMax);
}
