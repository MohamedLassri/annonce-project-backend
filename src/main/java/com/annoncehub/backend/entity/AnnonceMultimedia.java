package com.annoncehub.backend.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceMultimedia extends Annonce {
    private String typeAppareil; // PC, Téléphone, Jeux vidéo, Appareil photo
    private String etat; // Neuf, Comme neuf, Bon état, État correct
    private Boolean garantie; // true (Oui) ou false (Non)
}