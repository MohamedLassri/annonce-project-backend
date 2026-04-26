package com.annoncehub.backend.mapper;


import com.annoncehub.backend.dto.UserDTO;
import com.annoncehub.backend.entity.User;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class UserMapper {

    // Formateur pour afficher la date en français (ex: 15 février 2024)
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.FRENCH);

    /**
     * Convertit l'entité User vers le DTO (Sortie vers React)
     */
    public UserDTO toDTO(User entity) {
        if (entity == null) return null;

        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setEmail(entity.getEmail());
        dto.setTelephone(entity.getTelephone());
        dto.setRole(entity.getRole());

        // Transformation de la date pour le composant "Membre depuis"
        if (entity.getDateInscription() != null) {
            dto.setMembreDepuis(entity.getDateInscription().format(formatter));
        }

        return dto;
    }

    /**
     * Convertit le DTO vers l'entité User (Entrée depuis le formulaire "Modifier")
     */
    public User toEntity(UserDTO dto) {
        if (dto == null) return null;

        User entity = new User();
        entity.setId(dto.getId());
        entity.setNom(dto.getNom());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        entity.setRole(dto.getRole());

        // Note: La date d'inscription et le mot de passe ne sont généralement
        // pas modifiés via ce mapper pour des raisons de sécurité.

        return entity;
    }
}
