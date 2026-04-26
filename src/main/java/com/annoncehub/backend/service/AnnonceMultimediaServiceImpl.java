package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceMultimediaDTO;
import com.annoncehub.backend.entity.AnnonceMultimedia;
import com.annoncehub.backend.mapper.MultimediaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AnnonceMultimediaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnnonceMultimediaServiceImpl implements IAnnonceMultimediaService {
    @Autowired
    private AnnonceMultimediaRepository repository;

    @Autowired
    private MultimediaMapper multimediaMapper;

    @Override
    public AnnonceMultimediaDTO saveMultimedia(AnnonceMultimediaDTO dto) {
        AnnonceMultimedia entity = multimediaMapper.toEntity(dto);
        return multimediaMapper.toDTO(repository.save(entity));
    }

    @Override
    public List<AnnonceMultimediaDTO> getAllMultimedia() {
        return repository.findAll().stream()
                .map(multimediaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AnnonceMultimediaDTO> getMultimediaById(Long id) {
        return repository.findById(id).map(multimediaMapper::toDTO);
    }

    @Override
    public AnnonceMultimediaDTO updateMultimedia(Long id, AnnonceMultimediaDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setTitre(dto.getTitre());
            existing.setDescription(dto.getDescription());
            existing.setPrix(dto.getPrix());
            existing.setVille(dto.getVille());
            existing.setImageUrl(dto.getImageUrl());
            existing.setTypeAppareil(dto.getTypeAppareil());
            existing.setEtat(dto.getEtat());
            existing.setGarantie(dto.getGarantie());
            return multimediaMapper.toDTO(repository.save(existing));
        }).orElseThrow(() -> new RuntimeException("Annonce multimédia introuvable : " + id));
    }

    @Override
    public void deleteMultimedia(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<AnnonceMultimediaDTO> findByTypeAppareil(String type) {
        return repository.findByTypeAppareil(type).stream()
                .map(multimediaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceMultimediaDTO> findByEtat(String etat) {
        return repository.findByEtat(etat).stream()
                .map(multimediaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceMultimediaDTO> findByGarantie(Boolean garantie) {
        return repository.findByGarantie(garantie).stream()
                .map(multimediaMapper::toDTO)
                .collect(Collectors.toList());
    }
}