package com.annoncehub.backend.service;




import com.annoncehub.backend.dto.AlerteDTO;
import com.annoncehub.backend.dto.AnnonceDTO;
import com.annoncehub.backend.dto.ReclamationDTO;
import com.annoncehub.backend.dto.UserDTO;

import java.util.List;

public interface IUserService {




    // CREATE USER
    UserDTO createUser(UserDTO dto);

    // UPDATE USER
    UserDTO updateUser(Long id, UserDTO dto);
    // Récupérer toutes les annonces publiées par l'utilisateur
    List<AnnonceDTO> getUserAnnonces(Long userId);

    // Récupérer les informations du profil de l'utilisateur
    UserDTO getUserProfile(Long id);

    // Récupérer la liste des annonces mises en favoris
    List<AnnonceDTO> getUserFavoris(Long userId);

    // Optionnel : Ajouter une annonce aux favoris
    void ajouterAnnonceAuxFavoris(Long userId, Long annonceId);

    // Optionnel : Supprimer une annonce des favoris
    void supprimerAnnonceDesFavoris(Long userId, Long annonceId);



    // --- ALERTES ---
    // Récupérer la liste des alertes (Immo, Casablanca, etc.)
    List<AlerteDTO> getUserAlertes(Long userId);

    // Créer une nouvelle alerte (pour le bouton + Nouvelle alerte)
    void createAlerte(Long userId, AlerteDTO alerteDto);

    // Supprimer une alerte (Icône poubelle rouge)
    void deleteAlerte(Long alerteId);


    // --- RÉCLAMATIONS ---
    void deposerReclamation(Long userId, ReclamationDTO dto);
    List<ReclamationDTO> getUserReclamations(Long userId);


}