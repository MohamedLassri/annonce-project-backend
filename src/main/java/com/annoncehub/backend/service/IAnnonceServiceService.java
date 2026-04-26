package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceMultiserviceDTO;

import java.util.List;
import java.util.Optional;

public interface IAnnonceServiceService {
    // CRUD
    AnnonceMultiserviceDTO saveMultiservice(AnnonceMultiserviceDTO dto);
    List<AnnonceMultiserviceDTO> getAllMultiservices();
    Optional<AnnonceMultiserviceDTO> getMultiserviceById(Long id);
    AnnonceMultiserviceDTO updateMultiservice(Long id, AnnonceMultiserviceDTO dto);
    void deleteMultiservice(Long id);

    // RECHERCHE & FILTRES
    List<AnnonceMultiserviceDTO> findByTypeService(String type);
    List<AnnonceMultiserviceDTO> findByVille(String ville);
}