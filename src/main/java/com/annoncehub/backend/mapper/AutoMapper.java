package com.annoncehub.backend.mapper;

import com.annoncehub.backend.dto.AnnonceAutoDTO;
import com.annoncehub.backend.entity.AnnonceAuto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AutoMapper {
    @Autowired
    private AnnonceMapper commonMapper;

    public AnnonceAutoDTO toDTO(AnnonceAuto entity) {
        if (entity == null) return null;
        AnnonceAutoDTO dto = new AnnonceAutoDTO();
        commonMapper.mapCommonFields(entity, dto);
        dto.setTypeVehicule(entity.getTypeVehicule());
        dto.setMarque(entity.getMarque());
        dto.setModele(entity.getModele());
        dto.setAnnee(entity.getAnnee());
        dto.setKilometrage(entity.getKilometrage());
        dto.setCarburant(entity.getCarburant());
        return dto;
    }

    public AnnonceAuto toEntity(AnnonceAutoDTO dto) {
        if (dto == null) return null;
        AnnonceAuto entity = new AnnonceAuto();
        commonMapper.mapCommonToEntity(dto, entity);
        entity.setTypeVehicule(dto.getTypeVehicule());
        entity.setMarque(dto.getMarque());
        entity.setModele(dto.getModele());
        entity.setAnnee(dto.getAnnee());
        entity.setKilometrage(dto.getKilometrage());
        entity.setCarburant(dto.getCarburant());
        return entity;
    }
}