package com.annoncehub.backend.dto;



import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class AnnonceMultimediaDTO extends AnnonceDTO {
    private String typeAppareil; // PC, Téléphone, Jeux vidéo, Appareil photo
    private String etat;         // Neuf, Comme neuf, Bon état, État correct
    private Boolean garantie;    // true (Oui) ou false (Non)
}