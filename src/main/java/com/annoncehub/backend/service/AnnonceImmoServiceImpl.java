package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceImmoDTO;
import com.annoncehub.backend.entity.AnnonceImmobilier;
import com.annoncehub.backend.mapper.ImmoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AnnonceImmobilierRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnnonceImmoServiceImpl implements IAnnonceImmoService {
    @Autowired
    private AnnonceImmobilierRepository repository;



    @Autowired
    private ImmoMapper immoMapper;

    @Override
    public AnnonceImmoDTO saveImmo(AnnonceImmoDTO dto) {
        AnnonceImmobilier entity = immoMapper.toEntity(dto);
        AnnonceImmobilier saved = repository.save(entity);
        return immoMapper.toDTO(saved);
    }

    @Override
    public List<AnnonceImmoDTO> getAllImmos() {
        return repository.findAll().stream()
                .map(immoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AnnonceImmoDTO> getImmoById(Long id) {
        return repository.findById(id).map(immoMapper::toDTO);
    }

    @Override
    public AnnonceImmoDTO updateImmo(Long id, AnnonceImmoDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setTitre(dto.getTitre());
            existing.setDescription(dto.getDescription());
            existing.setPrix(dto.getPrix());
            existing.setVille(dto.getVille());
            existing.setImageUrl(dto.getImageUrl());
            existing.setTypeTransaction(dto.getTypeTransaction());
            existing.setTypeBien(dto.getTypeBien());
            existing.setSurface(dto.getSurface());
            existing.setNombreChambres(dto.getNombreChambres());

            return immoMapper.toDTO(repository.save(existing));
        }).orElseThrow(() -> new RuntimeException("Annonce Immobilière non trouvée : " + id));
    }

    @Override
    public void deleteImmo(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<AnnonceImmoDTO> findByTypeTransaction(String type) {
        return repository.findByTypeTransaction(type).stream()
                .map(immoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceImmoDTO> findByVille(String ville) {
        return repository.findByVilleContainingIgnoreCase(ville).stream()
                .map(immoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceImmoDTO> findBySurfaceMin(Double surface) {
        return repository.findByVilleAndSurfaceGreaterThanEqual(null, surface).stream() // Ou adapte ton repo
                .map(immoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceImmoDTO> findByNbChambres(Integer nb) {
        return repository.findByNombreChambres(nb).stream()
                .map(immoMapper::toDTO)
                .collect(Collectors.toList());
    }
    }
