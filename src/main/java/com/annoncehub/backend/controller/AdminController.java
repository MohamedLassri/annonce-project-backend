package com.annoncehub.backend.controller;

import com.annoncehub.backend.entity.Annonce;
import com.annoncehub.backend.entity.Reclamation;
import com.annoncehub.backend.entity.User;
import com.annoncehub.backend.service.IAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private IAdminService adminService;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(adminService.getDashboardStats());
    }

    // 2. Liste de toutes les annonces (Tableau "Toutes les annonces")
    @GetMapping("/annonces")
    public ResponseEntity<List<Annonce>> getAllAnnonces() {
        return ResponseEntity.ok(adminService.getAllAnnonces()); //
    }

    // 3. Liste de tous les utilisateurs (Tableau "Tous les utilisateurs")
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers()); //
    }

    // 4. Liste de toutes les réclamations (Tableau "Réclamations")
    @GetMapping("/reclamations")
    public ResponseEntity<List<Reclamation>> getAllReclamations() {
        return ResponseEntity.ok(adminService.getAllReclamations()); //
    }




}