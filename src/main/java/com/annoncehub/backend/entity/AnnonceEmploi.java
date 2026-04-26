package com.annoncehub.backend.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceEmploi extends Annonce {
    private String typeOffre; // CDD, CDI, Freelance, Stage
    private String entreprise;
    private String typeContrat;
    private Double salaire;
    private String experienceRequise;
}
