package com.annoncehub.backend.controller;
import com.annoncehub.backend.dto.AnnonceImmoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.annoncehub.backend.service.IAnnonceImmoService;

import java.util.List;

@RestController
@RequestMapping("/api/annonces/immobilier")
@CrossOrigin(origins = "http://localhost:3000")
public class AnnonceImmoController {

    @Autowired
    private IAnnonceImmoService immoService;



    @PostMapping
    public AnnonceImmoDTO create(@RequestBody AnnonceImmoDTO dto) {
        return immoService.saveImmo(dto);
    }

    @GetMapping
    public List<AnnonceImmoDTO> getAll() {
        return immoService.getAllImmos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonceImmoDTO> getById(@PathVariable Long id) {
        return immoService.getImmoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        immoService.deleteImmo(id);
        return ResponseEntity.noContent().build();
    }

    // --- RECHERCHES ET FILTRES ---

    @GetMapping("/search/transaction")
    public List<AnnonceImmoDTO> getByTransaction(@RequestParam String type) {
        return immoService.findByTypeTransaction(type);
    }

    @GetMapping("/search/ville")
    public List<AnnonceImmoDTO> getByVille(@RequestParam String v) {
        return immoService.findByVille(v);
    }

    @GetMapping("/filter/chambres")
    public List<AnnonceImmoDTO> getByNbChambres(@RequestParam Integer nb) {
        return immoService.findByNbChambres(nb);
    }
    // Filtrer par surface minimum
// URL test : /api/annonces/immo/filter/surface?min=60
    @GetMapping("/filter/surface")
    public List<AnnonceImmoDTO> getBySurfaceMin(@RequestParam Double min) {
        return immoService.findBySurfaceMin(min);
    }
}
