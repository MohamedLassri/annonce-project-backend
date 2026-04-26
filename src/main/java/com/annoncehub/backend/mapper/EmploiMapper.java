package com.annoncehub.backend.mapper;

import com.annoncehub.backend.dto.AnnonceEmploiDTO;
import com.annoncehub.backend.entity.AnnonceEmploi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


    @Component
    public class EmploiMapper {
        @Autowired
        private AnnonceMapper commonMapper;

        public AnnonceEmploiDTO toDTO(AnnonceEmploi entity) {
            if (entity == null) return null;
            AnnonceEmploiDTO dto = new AnnonceEmploiDTO();
            commonMapper.mapCommonFields(entity, dto);
            dto.setEntreprise(entity.getEntreprise());
            dto.setTypeOffre(entity.getTypeOffre());
            dto.setTypeContrat(entity.getTypeContrat());
            dto.setSalaire(entity.getSalaire());
            dto.setExperienceRequise(entity.getExperienceRequise());
            return dto;
        }

        public AnnonceEmploi toEntity(AnnonceEmploiDTO dto) {
            if (dto == null) return null;
            AnnonceEmploi entity = new AnnonceEmploi();
            commonMapper.mapCommonToEntity(dto, entity);
            entity.setEntreprise(dto.getEntreprise());
            entity.setTypeOffre(dto.getTypeOffre());
            entity.setTypeContrat(dto.getTypeContrat());
            entity.setSalaire(dto.getSalaire());
            entity.setExperienceRequise(dto.getExperienceRequise());
            return entity;
        }
    }
