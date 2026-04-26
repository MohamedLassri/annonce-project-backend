package com.annoncehub.backend.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceImmobilier extends Annonce {
    private String typeTransaction; // Vente, Location
    private String typeBien; // Appartement, Villa
    private Double surface;
    private Integer nombreChambres;
}