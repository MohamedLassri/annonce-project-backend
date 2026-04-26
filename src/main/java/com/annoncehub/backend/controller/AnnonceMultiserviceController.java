package com.annoncehub.backend.controller;



import com.annoncehub.backend.dto.AnnonceMultiserviceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.annoncehub.backend.service.IAnnonceServiceService;

import java.util.List;

@RestController
@RequestMapping("/api/annonces/multiservices")
@CrossOrigin(origins = "http://localhost:3000")
public class AnnonceMultiserviceController {

    @Autowired
    private IAnnonceServiceService serviceInterface;

    @PostMapping
    public ResponseEntity<AnnonceMultiserviceDTO> create(@RequestBody AnnonceMultiserviceDTO dto) {
        return ResponseEntity.ok(serviceInterface.saveMultiservice(dto));
    }

    @GetMapping
    public List<AnnonceMultiserviceDTO> getAll() {
        return serviceInterface.getAllMultiservices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnnonceMultiserviceDTO> getById(@PathVariable Long id) {
        return serviceInterface.getMultiserviceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnnonceMultiserviceDTO> update(@PathVariable Long id, @RequestBody AnnonceMultiserviceDTO dto) {
        return ResponseEntity.ok(serviceInterface.updateMultiservice(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceInterface.deleteMultiservice(id);
        return ResponseEntity.noContent().build();
    }

    // --- RECHERCHES ---

    @GetMapping("/search/type")
    public List<AnnonceMultiserviceDTO> getByType(@RequestParam String type) {
        return serviceInterface.findByTypeService(type);
    }

    @GetMapping("/search/ville")
    public List<AnnonceMultiserviceDTO> getByVille(@RequestParam String v) {
        return serviceInterface.findByVille(v);
    }
}