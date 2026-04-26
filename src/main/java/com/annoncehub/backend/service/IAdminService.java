package com.annoncehub.backend.service;

import com.annoncehub.backend.entity.Annonce;
import com.annoncehub.backend.entity.Reclamation;
import com.annoncehub.backend.entity.User;

import java.util.List;
import java.util.Map;

public interface IAdminService {
    Map<String, Object> getDashboardStats();



    // --- Les nouvelles méthodes pour tes listes ---
    List<Annonce> getAllAnnonces();

    List<User> getAllUsers();

    List<Reclamation> getAllReclamations();
}