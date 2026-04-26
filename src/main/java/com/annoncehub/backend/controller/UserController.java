package com.annoncehub.backend.controller;

import com.annoncehub.backend.dto.AlerteDTO;
import com.annoncehub.backend.dto.AnnonceDTO;
import com.annoncehub.backend.dto.ReclamationDTO;
import com.annoncehub.backend.dto.UserDTO;
import com.annoncehub.backend.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000") // Pour ton frontend React
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.createUser(dto));
    }


    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.updateUser(id, dto));
    }
    // --- PROFIL ---

    // Récupérer les infos de Mohammed Alami (Nom, Tel, Email...)
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserProfile(id));
    }

    // --- FAVORIS ---

    // Récupérer la liste des favoris pour l'afficher sur la page dédiée
    @GetMapping("/{id}/favoris")
    public ResponseEntity<List<AnnonceDTO>> getFavoris(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserFavoris(id));
    }

    // Ajouter un favori (quand on clique sur le coeur)
    @PostMapping("/{userId}/favoris/{annonceId}")
    public ResponseEntity<String> ajouterFavori(@PathVariable Long userId, @PathVariable Long annonceId) {
        userService.ajouterAnnonceAuxFavoris(userId, annonceId);
        return ResponseEntity.ok("Annonce ajoutée aux favoris");
    }

    // Supprimer un favori
    @DeleteMapping("/{userId}/favoris/{annonceId}")
    public ResponseEntity<Void> supprimerFavori(@PathVariable Long userId, @PathVariable Long annonceId) {
        userService.supprimerAnnonceDesFavoris(userId, annonceId);
        return ResponseEntity.noContent().build();
    }

    // Récupérer les annonces postées par l'utilisateur (ex: pour l'onglet "Mes annonces")
    @GetMapping("/{id}/annonces")
    public ResponseEntity<List<AnnonceDTO>> getUserAnnonces(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserAnnonces(id));
    }


    // 1. Envoyer une réclamation
    @PostMapping("/{userId}/reclamations")
    public ResponseEntity<Void> addReclamation(@PathVariable Long userId, @RequestBody ReclamationDTO dto) {
        userService.deposerReclamation(userId, dto);
        return ResponseEntity.ok().build();
    }

    // 2. Voir ses réclamations (pour le tableau de ton image)
    @GetMapping("/{userId}/reclamations")
    public List<ReclamationDTO> getReclamations(@PathVariable Long userId) {
        return userService.getUserReclamations(userId);
    }

    @GetMapping("/{userId}/alertes")
    public List<AlerteDTO> getAlertes(@PathVariable Long userId) {
        return userService.getUserAlertes(userId);
    }

    @PostMapping("/{userId}/alertes")
    public ResponseEntity<Void> createAlerte(@PathVariable Long userId, @RequestBody AlerteDTO dto) {
        userService.createAlerte(userId, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/alertes/{id}")
    public ResponseEntity<Void> deleteAlerte(@PathVariable Long id) {
        userService.deleteAlerte(id);
        return ResponseEntity.noContent().build();
    }
}