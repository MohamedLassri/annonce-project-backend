package com.annoncehub.backend.mapper;


import com.annoncehub.backend.dto.AnnonceImmoDTO;
import com.annoncehub.backend.entity.AnnonceImmobilier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ImmoMapper {

    @Autowired
    private AnnonceMapper commonMapper; // On injecte le mapper de base

    // Transformer l'entité (Base de données) en DTO (Frontend)
    public AnnonceImmoDTO toDTO(AnnonceImmobilier entity) {
        if (entity == null) return null;

        AnnonceImmoDTO dto = new AnnonceImmoDTO();

        // 1. On mappe les champs communs (id, titre, prix, ville, etc.)
        commonMapper.mapCommonFields(entity, dto);

        // 2. On mappe les champs spécifiques à l'immobilier
        dto.setTypeTransaction(entity.getTypeTransaction());
        dto.setTypeBien(entity.getTypeBien());
        dto.setSurface(entity.getSurface());
        dto.setNombreChambres(entity.getNombreChambres());

        return dto;
    }

    // Transformer le DTO (Frontend) en Entité (Base de données)
    public AnnonceImmobilier toEntity(AnnonceImmoDTO dto) {
        if (dto == null) return null;

        AnnonceImmobilier entity = new AnnonceImmobilier();

        // 1. On mappe les champs communs vers l'entité
        commonMapper.mapCommonToEntity(dto, entity);

        // 2. On mappe les champs spécifiques
        entity.setTypeTransaction(dto.getTypeTransaction());
        entity.setTypeBien(dto.getTypeBien());
        entity.setSurface(dto.getSurface());
        entity.setNombreChambres(dto.getNombreChambres());

        return entity;
    }
}
