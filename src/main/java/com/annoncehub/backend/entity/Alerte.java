package com.annoncehub.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
/*public class Alerte extends Annonce {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String categorie; // ex: Immobilier
    private String type;      // ex: location
    private String motsCles;  // ex: villa, casablanca
    private String ville;
    private Double prixMax;
    private LocalDate dateCreation;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // L'utilisateur qui a créé l'alerte
}*/

public class Alerte extends Annonce {

    private String categorie;
    private String type;
    private String motsCles;
    private String ville;
    private Double prixMax;
    private LocalDate dateCreation;
}