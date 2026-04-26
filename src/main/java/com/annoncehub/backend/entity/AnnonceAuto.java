package com.annoncehub.backend.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceAuto extends Annonce {
    private String typeVehicule; // Voiture, Moto, Bateau
    private String marque;
    private String modele;
    private Integer annee;
    private Integer kilometrage;
    private String carburant;
}
