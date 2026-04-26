package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceAutoDTO;
import com.annoncehub.backend.entity.AnnonceAuto;
import com.annoncehub.backend.mapper.AutoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AnnonceAutoRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class AnnonceAutoServiceImpl implements IAnnonceAutoService {

    @Autowired
    private AnnonceAutoRepository repository;

    @Autowired
    private AutoMapper autoMapper;

    @Override
    public AnnonceAutoDTO saveAuto(AnnonceAutoDTO dto) {
        // 1. DTO -> Entity
        AnnonceAuto entity = autoMapper.toEntity(dto);
        // 2. Sauvegarde en base
        AnnonceAuto saved = repository.save(entity);
        // 3. Entity -> DTO
        return autoMapper.toDTO(saved);
    }

    @Override
    public AnnonceAutoDTO updateAuto(Long id, AnnonceAutoDTO dto) {
        return repository.findById(id).map(existing -> {
            // Mise à jour des champs de l'entité existante avec les données du DTO
            existing.setTitre(dto.getTitre());
            existing.setDescription(dto.getDescription());
            existing.setPrix(dto.getPrix());
            existing.setVille(dto.getVille());
            existing.setImageUrl(dto.getImageUrl());
            existing.setMarque(dto.getMarque());
            existing.setModele(dto.getModele());
            existing.setKilometrage(dto.getKilometrage());
            existing.setCarburant(dto.getCarburant());
            existing.setTypeVehicule(dto.getTypeVehicule());
            existing.setAnnee(dto.getAnnee());

            AnnonceAuto updated = repository.save(existing);
            return autoMapper.toDTO(updated);
        }).orElseThrow(() -> new RuntimeException("Annonce non trouvée avec l'id : " + id));
    }

    @Override
    public Optional<AnnonceAutoDTO> getAutoById(Long id) {
        // Récupère l'entité et la convertit en DTO si elle existe
        return repository.findById(id).map(autoMapper::toDTO);
    }

    @Override
    public List<AnnonceAutoDTO> getAllAutos() {
        // Récupère toutes les entités et les transforme en liste de DTOs
        return repository.findAll().stream()
                .map(autoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceAutoDTO> searchByMarque(String marque) {
        return repository.findByMarque(marque).stream()
                .map(autoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceAutoDTO> searchByPrixMax(Double prixMax) {
        return repository.findAll().stream()
                .filter(a -> a.getPrix() <= prixMax)
                .map(autoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAuto(Long id) {
        repository.deleteById(id);
    }
}