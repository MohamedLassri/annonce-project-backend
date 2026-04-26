package com.annoncehub.backend.controller;
import com.annoncehub.backend.dto.AnnonceEmploiDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.annoncehub.backend.service.IAnnonceEmploiService;

import java.util.List;

@RestController
@RequestMapping("/api/annonces/emploi")
@CrossOrigin(origins = "http://localhost:3000") // Connexion avec React
public class AnnonceEmploiController {
    @Autowired
    private IAnnonceEmploiService emploiService;
    @PostMapping
    public ResponseEntity<AnnonceEmploiDTO> create(@RequestBody AnnonceEmploiDTO dto) {
        return ResponseEntity.ok(emploiService.saveEmploi(dto));
    }

    @GetMapping
    public List<AnnonceEmploiDTO> getAll() {
        return emploiService.getAllEmplois();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonceEmploiDTO> getById(@PathVariable Long id) {
        return emploiService.getEmploiById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnnonceEmploiDTO> update(@PathVariable Long id, @RequestBody AnnonceEmploiDTO dto) {
        return ResponseEntity.ok(emploiService.updateEmploi(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        emploiService.deleteEmploi(id);
        return ResponseEntity.noContent().build();
    }
    // 6. Rechercher par entreprise
    // URL: /api/annonces/emploi/search/entreprise?nom=Google
    @GetMapping("/search/entreprise")
    public List<AnnonceEmploiDTO> getByEntreprise(@RequestParam String nom) {
        return emploiService.findByEntreprise(nom);
    }

    // 7. Rechercher par type d'offre (Freelance, Stage, etc.)
    // URL: /api/annonces/emploi/search/type?t=Stage
    @GetMapping("/search/type")
    public List<AnnonceEmploiDTO> getByTypeOffre(@RequestParam String t) {
        return emploiService.findByTypeOffre(t);
    }

    // 8. Filtrer par salaire minimum
    // URL: /api/annonces/emploi/filter/salaire?min=5000
    @GetMapping("/filter/salaire")
    public List<AnnonceEmploiDTO> getBySalaireMin(@RequestParam Double min) {
        return emploiService.findBySalaireMin(min);
    }
}
