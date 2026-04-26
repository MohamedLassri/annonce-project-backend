package com.annoncehub.backend.dto;

import lombok.Data;

import java.util.List;

@Data
public class AlerteDTO {
    private Long id;
    private String categorie;
    private String type;
    private List<String> motsCles; // On transforme la String en Liste pour les "tags"
    private String ville;
    private Double prix;
    private String dateCreation;
}
