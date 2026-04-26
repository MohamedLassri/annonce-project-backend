package com.annoncehub.backend.service;

import com.annoncehub.backend.entity.Annonce;
import com.annoncehub.backend.entity.Reclamation;
import com.annoncehub.backend.entity.User;
import com.annoncehub.backend.repository.AnnonceRepository;
import com.annoncehub.backend.repository.UserRepository;
import com.annoncehub.backend.repository.ReclamationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminServiceImpl implements IAdminService {

    @Autowired private UserRepository userRepository;
    @Autowired private AnnonceRepository annonceRepository;
    @Autowired private ReclamationRepository reclamationRepository;

    @Override
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // 1. Total Utilisateurs
        stats.put("totalUsers", userRepository.count());

        // 2. Total Annonces
        stats.put("totalAnnonces", annonceRepository.count());

        // 3. Somme des Vues
        Long views = annonceRepository.sumAllViews();
        stats.put("totalViews", (views != null) ? views : 0);

        // 4. Réclamations en attente
        stats.put("pendingReclamations", reclamationRepository.countByStatut("pending"));

        return stats;
    }


    @Override
    public List<Annonce> getAllAnnonces() {
        return annonceRepository.findAll(); // Pour l'onglet "Annonces"
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll(); // Pour l'onglet "Utilisateurs"
    }

    @Override
    public List<Reclamation> getAllReclamations() {
        return reclamationRepository.findAll(); // Pour l'onglet "Réclamations"
    }
}