package com.annoncehub.backend.mapper;

import com.annoncehub.backend.dto.AnnonceMultimediaDTO;
import com.annoncehub.backend.entity.AnnonceMultimedia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MultimediaMapper {
    @Autowired
    private AnnonceMapper commonMapper;

    public AnnonceMultimediaDTO toDTO(AnnonceMultimedia entity) {
        if (entity == null) return null;
        AnnonceMultimediaDTO dto = new AnnonceMultimediaDTO();
        commonMapper.mapCommonFields(entity, dto);
        dto.setTypeAppareil(entity.getTypeAppareil());
        dto.setEtat(entity.getEtat());
        dto.setGarantie(entity.getGarantie());
        return dto;
    }

    public AnnonceMultimedia toEntity(AnnonceMultimediaDTO dto) {
        if (dto == null) return null;
        AnnonceMultimedia entity = new AnnonceMultimedia();
        commonMapper.mapCommonToEntity(dto, entity);
        entity.setTypeAppareil(dto.getTypeAppareil());
        entity.setEtat(dto.getEtat());
        entity.setGarantie(dto.getGarantie());
        return entity;
    }
}