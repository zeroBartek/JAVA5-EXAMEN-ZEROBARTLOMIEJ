package com.example.demo.services;

import com.example.demo.dto.AuteurDTO;
import com.example.demo.entities.Auteur;
import com.example.demo.entities.Livre;
import com.example.demo.repositories.AuteurRepository;
import com.example.demo.repositories.LivreRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuteurService {

    private final LivreRepository livreRepository;
    private final AuteurRepository auteurRepository;

    public AuteurService(LivreRepository livreRepository,AuteurRepository auteurRepository) {
        this.livreRepository = livreRepository;
        this.auteurRepository = auteurRepository;
    }

    public AuteurDTO createAuteur(AuteurDTO auteurDTO) {

        Auteur auteur = new Auteur();
        auteur.setNom(auteurDTO.getNom());
        auteur.setPrenom(auteurDTO.getPrenom());

        Auteur savedAuteur = auteurRepository.save(auteur);

        return new AuteurDTO(savedAuteur.getId(), savedAuteur.getNom(), savedAuteur.getPrenom(), null);
    }

    public List<AuteurDTO> getAllAuteurs() {
        return auteurRepository.findAll().stream()
                .map(auteur -> new AuteurDTO(auteur.getId(), auteur.getNom(), auteur.getPrenom(), auteur.getLivres() != null ? auteur.getLivres().stream().map(Livre::getId).collect(Collectors.toList()) : new ArrayList<>()))
                .collect(Collectors.toList());
    }

    public AuteurDTO getAuteurById(Long id) {
        Auteur auteur = auteurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("auteur non trouvé."));

        return new AuteurDTO(auteur.getId(), auteur.getNom(), auteur.getPrenom(), auteur.getLivres() != null ? auteur.getLivres().stream().map(Livre::getId)
                        .collect(Collectors.toList())
                        : new ArrayList<>()
        );
    }

}
