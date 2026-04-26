package com.annoncehub.backend.mapper;

import com.annoncehub.backend.dto.AnnonceDTO;
import com.annoncehub.backend.entity.Annonce;
import org.springframework.stereotype.Component;

@Component
public class AnnonceMapper {


    // --- LA MÉTHODE QUI MANQUE ---
    public AnnonceDTO toDTO(Annonce entity) {
        if (entity == null) return null;

        AnnonceDTO dto = new AnnonceDTO();
        // On appelle ta méthode utilitaire pour remplir les champs
        mapCommonFields(entity, dto);
        return dto;
    }


    // Méthode utilitaire pour les champs communs
    public void mapCommonFields(Annonce entity, AnnonceDTO dto) {
        dto.setId(entity.getId());
        dto.setTitre(entity.getTitre());
        dto.setDescription(entity.getDescription());
        dto.setPrix(entity.getPrix());
        dto.setVille(entity.getVille());
        dto.setDatePublication(entity.getDatePublication());
        dto.setImageUrl(entity.getImageUrl());
    }

    public void mapCommonToEntity(AnnonceDTO dto, Annonce entity) {
        entity.setTitre(dto.getTitre());
        entity.setDescription(dto.getDescription());
        entity.setPrix(dto.getPrix());
        entity.setVille(dto.getVille());
        entity.setImageUrl(dto.getImageUrl());
        // La date est souvent gérée par le système au moment du save
    }
}