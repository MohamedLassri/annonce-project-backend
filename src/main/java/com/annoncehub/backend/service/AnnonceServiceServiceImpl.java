package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AnnonceMultiserviceDTO;
import com.annoncehub.backend.entity.AnnonceMultiservice;
import com.annoncehub.backend.mapper.MultiserviceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AnnonceMultiserviceRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnnonceServiceServiceImpl implements IAnnonceServiceService {
    @Autowired
    private AnnonceMultiserviceRepository repository;

    @Autowired
    private MultiserviceMapper multiserviceMapper;

    @Override
    public AnnonceMultiserviceDTO saveMultiservice(AnnonceMultiserviceDTO dto) {
        AnnonceMultiservice entity = multiserviceMapper.toEntity(dto);
        return multiserviceMapper.toDTO(repository.save(entity));
    }

    @Override
    public List<AnnonceMultiserviceDTO> getAllMultiservices() {
        return repository.findAll().stream()
                .map(multiserviceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AnnonceMultiserviceDTO> getMultiserviceById(Long id) {
        return repository.findById(id).map(multiserviceMapper::toDTO);
    }

    @Override
    public AnnonceMultiserviceDTO updateMultiservice(Long id, AnnonceMultiserviceDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setTitre(dto.getTitre());
            existing.setDescription(dto.getDescription());
            existing.setPrix(dto.getPrix());
            existing.setVille(dto.getVille());
            existing.setImageUrl(dto.getImageUrl());
            existing.setTypeService(dto.getTypeService());
            return multiserviceMapper.toDTO(repository.save(existing));
        }).orElseThrow(() -> new RuntimeException("Service introuvable avec l'id : " + id));
    }

    @Override
    public void deleteMultiservice(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<AnnonceMultiserviceDTO> findByTypeService(String type) {
        return repository.findByTypeService(type).stream()
                .map(multiserviceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnonceMultiserviceDTO> findByVille(String ville) {
        return repository.findByVilleContainingIgnoreCase(ville).stream()
                .map(multiserviceMapper::toDTO)
                .collect(Collectors.toList());
    }
}