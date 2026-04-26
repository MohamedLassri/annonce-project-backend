package com.annoncehub.backend.dto;

import lombok.Data;

@Data
public class AnnonceEmploiDTO extends AnnonceDTO {
    private String typeOffre;
    private String entreprise;
    private String typeContrat;
    private Double salaire;
    private String experienceRequise;
}
