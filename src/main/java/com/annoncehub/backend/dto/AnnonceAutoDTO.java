package com.annoncehub.backend.dto;



import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceAutoDTO extends AnnonceDTO {
    private String typeVehicule; // Voiture, Moto, Bateau
    private String marque;
    private String modele;
    private Integer annee;
    private Integer kilometrage;
    private String carburant;
}