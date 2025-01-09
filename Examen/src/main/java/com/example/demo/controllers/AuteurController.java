package com.example.demo.controllers;

import com.example.demo.dto.AuteurDTO;
import com.example.demo.services.AuteurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class AuteurController {

    private final AuteurService auteurService;

    public AuteurController(AuteurService auteurService) {
        this.auteurService = auteurService;
    }

    @GetMapping("/auteurs")
    public List<AuteurDTO> getAllAuteurs() {
        return auteurService.getAllAuteurs();
    }

    @PostMapping("/auteurs")
    public AuteurDTO createAuteur(@RequestBody AuteurDTO auteurDTO) {
        return auteurService.createAuteur(auteurDTO);
    }

    @GetMapping("/auteurs/{id}")
    public ResponseEntity<AuteurDTO> getAuteurById(@PathVariable Long id) {
        AuteurDTO auteur = auteurService.getAuteurById(id);
        return auteur != null ? ResponseEntity.ok(auteur) : ResponseEntity.notFound().build();
    }


}
