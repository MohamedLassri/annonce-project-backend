package com.annoncehub.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED) // Crée des tables séparées liées par l'ID
@Data
public abstract class Annonce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private Double prix;
    private String ville;
    private LocalDateTime datePublication = LocalDateTime.now();
    private String imageUrl;
    @Column(columnDefinition = "int default 0")
    private int vues = 0;
    // Relation avec l'utilisateur (à ajouter plus tard)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;
}