package com.annoncehub.backend.controller;

import com.annoncehub.backend.dto.AnnonceMultimediaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.annoncehub.backend.service.IAnnonceMultimediaService;

import java.util.List;

@RestController
@RequestMapping("/api/annonces/multimedia")
@CrossOrigin(origins = "http://localhost:3000")
public class AnnonceMultimediaController {

    @Autowired
    private IAnnonceMultimediaService multimediaService;

    // 1. Créer une annonce Multimédia (CREATE)
    @PostMapping
    public ResponseEntity<AnnonceMultimediaDTO> create(@RequestBody AnnonceMultimediaDTO dto) {
        return ResponseEntity.ok(multimediaService.saveMultimedia(dto));
    }

    // 2. Récupérer toutes les annonces (READ ALL)
    @GetMapping
    public List<AnnonceMultimediaDTO> getAll() {
        return multimediaService.getAllMultimedia();
    }

    // 3. Récupérer une annonce par ID (READ ONE)
    @GetMapping("/{id}")
    public ResponseEntity<AnnonceMultimediaDTO> getById(@PathVariable Long id) {
        return multimediaService.getMultimediaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Modifier une annonce (UPDATE)
    @PutMapping("/{id}")
    public ResponseEntity<AnnonceMultimediaDTO> update(@PathVariable Long id, @RequestBody AnnonceMultimediaDTO dto) {
        try {
            return ResponseEntity.ok(multimediaService.updateMultimedia(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. Supprimer une annonce (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        multimediaService.deleteMultimedia(id);
        return ResponseEntity.noContent().build();
    }




    // Filtrer par type (PC, Téléphone...) -> /api/annonces/multimedia/search/type?t=PC
    @GetMapping("/search/type")
    public List<AnnonceMultimediaDTO> getByType(@RequestParam String t) {
        return multimediaService.findByTypeAppareil(t);
    }

    // Filtrer par état -> /api/annonces/multimedia/search/etat?e=Neuf
    @GetMapping("/search/etat")
    public List<AnnonceMultimediaDTO> getByEtat(@RequestParam String e) {
        return multimediaService.findByEtat(e);
    }

    // Filtrer par garantie -> /api/annonces/multimedia/filter/garantie?status=true
    @GetMapping("/filter/garantie")
    public List<AnnonceMultimediaDTO> getByGarantie(@RequestParam Boolean status) {
        return multimediaService.findByGarantie(status);
    }
}