package com.example.demo.controllers;

import com.example.demo.dto.LivreDTO;
import com.example.demo.services.LivreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class LivreController {
    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping("/livres")
    public List<LivreDTO> getAllLivres() {
        return livreService.getAllLivres();
    }

    @GetMapping("/livres/{id}")
    public ResponseEntity<LivreDTO> getLivreById(@PathVariable Long id) {
        LivreDTO livre = livreService.getLivreById(id);
        return livre != null ? ResponseEntity.ok(livre) : ResponseEntity.notFound().build();
    }

    @PostMapping("/livres")
    public LivreDTO createLivre(@RequestBody LivreDTO livreDTO) {
        return livreService.createLivre(livreDTO);
    }

    @PutMapping("/livres/{id}")
    public ResponseEntity<LivreDTO> updateLivre(@PathVariable Long id, @RequestBody LivreDTO livreDTO) {
        LivreDTO updatedlivre = livreService.updateLivre(id, livreDTO);
        return updatedlivre != null ? ResponseEntity.ok(updatedlivre) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/livres/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        livreService.deleteLivre(id);
        return ResponseEntity.noContent().build();
    }
}
