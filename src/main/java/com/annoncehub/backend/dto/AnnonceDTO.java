package com.annoncehub.backend.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public  class AnnonceDTO {
    private Long id;
    private String titre;
    private String description;
    private Double prix;
    private String ville;
    private LocalDateTime datePublication;
    private String imageUrl;
}