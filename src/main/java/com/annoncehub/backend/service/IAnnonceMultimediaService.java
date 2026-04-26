package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceMultimediaDTO;

import java.util.List;
import java.util.Optional;

public interface IAnnonceMultimediaService {
    // CRUD
    AnnonceMultimediaDTO saveMultimedia(AnnonceMultimediaDTO dto);
    List<AnnonceMultimediaDTO> getAllMultimedia();
    Optional<AnnonceMultimediaDTO> getMultimediaById(Long id);
    AnnonceMultimediaDTO updateMultimedia(Long id, AnnonceMultimediaDTO dto);
    void deleteMultimedia(Long id);

    // RECHERCHE & FILTRES
    List<AnnonceMultimediaDTO> findByTypeAppareil(String type);
    List<AnnonceMultimediaDTO> findByEtat(String etat);
    List<AnnonceMultimediaDTO> findByGarantie(Boolean garantie);
}