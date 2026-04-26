package com.annoncehub.backend.service;


import com.annoncehub.backend.dto.AnnonceEmploiDTO;
import com.annoncehub.backend.entity.AnnonceEmploi;
import com.annoncehub.backend.mapper.EmploiMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AnnonceEmploiRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnnonceEmploiServiceImpl implements IAnnonceEmploiService {

    @Autowired
    private AnnonceEmploiRepository repository;

    @Autowired
    private EmploiMapper emploiMapper;

    @Override
    public AnnonceEmploiDTO saveEmploi(AnnonceEmploiDTO dto) {
        AnnonceEmploi entity = emploiMapper.toEntity(dto);
        AnnonceEmploi saved = repository.save(entity);
        return emploiMapper.toDTO(saved);
    }

    @Override
    public List<AnnonceEmploiDTO> getAllEmplois() {
        return repository.findAll().stream()
                .map(emploiMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AnnonceEmploiDTO> getEmploiById(Long id) {
        return repository.findById(id).map(emploiMapper::toDTO);
    }

    @Override
    public AnnonceEmploiDTO updateEmploi(Long id, AnnonceEmploiDTO dto) {
        return repository.findById(id).map(existing -> {
            // Mise à jour des champs communs
            existing.setTitre(dto.getTitre());
            existing.setDescription(dto.getDescription());
            existing.setPrix(dto.getPrix());
            existing.setVille(dto.getVille());
            existing.setImageUrl(dto.getImageUrl());
            // Mise à jour des champs spécifiques Emploi
            existing.setEntreprise(dto.getEntreprise());
            existing.setTypeOffre(dto.getTypeOffre());
            existing.setTypeContrat(dto.getTypeContrat());
            existing.setSalaire(dto.getSalaire());
            existing.setExperienceRequise(dto.getExperienceRequise());

            AnnonceEmploi updated = repository.save(existing);
            return emploiMapper.toDTO(updated);
        }).orElseThrow(() -> new RuntimeException("Offre d'emploi non trouvée avec l'id : " + id));
    }

    @Override
    public void deleteEmploi(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<AnnonceEmploiDTO> findByEntreprise(String entreprise) {
        return repository.findByEntrepriseContainingIgnoreCase(entreprise).stream()
                .map(emploiMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceEmploiDTO> findByTypeOffre(String typeOffre) {
        return repository.findByTypeOffre(typeOffre).stream()
                .map(emploiMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceEmploiDTO> findBySalaireMin(Double salaireMin) {
        return repository.findAll().stream()
                .filter(e -> e.getSalaire() != null && e.getSalaire() >= salaireMin)
                .map(emploiMapper::toDTO)
                .collect(Collectors.toList());
    }
}