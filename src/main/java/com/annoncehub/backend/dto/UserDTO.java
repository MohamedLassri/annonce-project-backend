package com.annoncehub.backend.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String nom;
    private String email;
    private String telephone;
    private String motDePasse;
    private String membreDepuis; // Formaté pour l'affichage (ex: "15 février 2024")
    private String role;
}
