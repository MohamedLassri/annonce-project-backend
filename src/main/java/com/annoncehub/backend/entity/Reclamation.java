package com.annoncehub.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Reclamation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sujet; // "Annonce frauduleuse"

    @Column(columnDefinition = "TEXT")
    private String message;

    private String statut = "pending"; // pending, resolved, rejected
    private LocalDateTime dateCreation = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // L'utilisateur qui a déposé la plainte
}