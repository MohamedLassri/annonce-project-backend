package com.annoncehub.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToMany(mappedBy = "user") // "user" doit être le nom du champ dans la classe Annonce
    private List<Annonce> mesAnnonces = new ArrayList<>();
    private String nom;
    private String email;
    private String motDePasse;
    private String telephone;
    private LocalDate dateInscription;
    private String role; // "USER" ou "ADMIN"

    @ManyToMany
    @JoinTable(
            name = "user_favoris",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "annonce_id")
    )
    private Set<Annonce> favoris = new HashSet<>();
}