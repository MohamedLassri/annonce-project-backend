package com.annoncehub.backend.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceMultiservice extends Annonce {
    private String typeService; // Mariage, Cours de soutien, Services divers
    // Les champs titre, description, prix, ville sont hérités de la classe Annonce
}