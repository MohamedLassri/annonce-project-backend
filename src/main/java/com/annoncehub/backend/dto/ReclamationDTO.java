package com.annoncehub.backend.dto;



import lombok.Data;

@Data
public class ReclamationDTO {
    private Long id;
    private String sujet;
    private String message;
    private String utilisateurNom; // Pour afficher "Fatima Zahra"
    private String statut;
    private String date; // Formaté pour ton interface : "14 avr. 2026, 18:00"
}