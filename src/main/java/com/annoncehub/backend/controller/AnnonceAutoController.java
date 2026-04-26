package com.annoncehub.backend.controller;

import com.annoncehub.backend.dto.AnnonceAutoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.annoncehub.backend.service.IAnnonceAutoService;

import java.util.List;

@RestController
@RequestMapping("/api/annonces/auto")
@CrossOrigin(origins = "http://localhost:3000") // Indispensable pour votre frontend React
public class AnnonceAutoController {

    @Autowired
    private IAnnonceAutoService autoService;

    // 1. Publier une annonce (CREATE)
    @PostMapping
    public ResponseEntity<AnnonceAutoDTO> create(@RequestBody AnnonceAutoDTO dto) {
        return ResponseEntity.ok(autoService.saveAuto(dto));
    }

    // 2. Récupérer tout (READ ALL)
    @GetMapping
    public List<AnnonceAutoDTO> getAll() {
        return autoService.getAllAutos();
    }

    // 3. Récupérer une seule annonce par ID (READ ONE)
    @GetMapping("/{id}")
    public ResponseEntity<AnnonceAutoDTO> getById(@PathVariable Long id) {
        return autoService.getAutoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Modifier une annonce (UPDATE)
    @PutMapping("/{id}")
    public ResponseEntity<AnnonceAutoDTO> update(@PathVariable Long id, @RequestBody AnnonceAutoDTO dto) {
        try {
            return ResponseEntity.ok(autoService.updateAuto(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. Supprimer une annonce (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        autoService.deleteAuto(id);
        return ResponseEntity.noContent().build();
    }

    // 6. Rechercher par marque (SEARCH)
    // URL: /api/annonces/auto/search?marque=BMW
    @GetMapping("/search")
    public List<AnnonceAutoDTO> getByMarque(@RequestParam String marque) {
        return autoService.searchByMarque(marque);
    }

    // 7. Filtrer par prix maximum (FILTER)
    // URL: /api/annonces/auto/filter?prixMax=200000
    @GetMapping("/filter")
    public List<AnnonceAutoDTO> getByPrixMax(@RequestParam Double prixMax) {
        return autoService.searchByPrixMax(prixMax);
    }
}