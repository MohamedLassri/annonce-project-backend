package com.annoncehub.backend.mapper;

import com.annoncehub.backend.dto.AnnonceMultiserviceDTO;
import com.annoncehub.backend.entity.AnnonceMultiservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MultiserviceMapper {
    @Autowired
    private AnnonceMapper commonMapper;

    public AnnonceMultiserviceDTO toDTO(AnnonceMultiservice entity) {
        if (entity == null) return null;
        AnnonceMultiserviceDTO dto = new AnnonceMultiserviceDTO();
        commonMapper.mapCommonFields(entity, dto);
        dto.setTypeService(entity.getTypeService());
        return dto;
    }

    public AnnonceMultiservice toEntity(AnnonceMultiserviceDTO dto) {
        if (dto == null) return null;
        AnnonceMultiservice entity = new AnnonceMultiservice();
        commonMapper.mapCommonToEntity(dto, entity);
        entity.setTypeService(dto.getTypeService());
        return entity;
    }
}
