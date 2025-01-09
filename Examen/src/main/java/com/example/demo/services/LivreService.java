package com.example.demo.services;

import com.example.demo.dto.LivreDTO;
import com.example.demo.entities.Auteur;
import com.example.demo.entities.Livre;
import com.example.demo.repositories.AuteurRepository;
import com.example.demo.repositories.LivreRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LivreService {
    private final LivreRepository livreRepository;
    private final AuteurRepository auteurRepository;

    public LivreService(LivreRepository livreRepository,AuteurRepository auteurRepository) {
        this.livreRepository = livreRepository;
        this.auteurRepository = auteurRepository;
    }

    public List<LivreDTO> getAllLivres() {
        return livreRepository.findAll().stream()
                .map(livre -> new LivreDTO(livre.getId(), livre.getTitre(), livre.getGenre(), livre.getAuteur().getId()))
                .collect(Collectors.toList());
    }

    public void deleteLivre(Long id) {
        livreRepository.deleteById(id);
    }

    public LivreDTO updateLivre(Long id, LivreDTO livreDTO) {
        Optional<Livre> existingLivre = livreRepository.findById(id);
        if (existingLivre.isEmpty()) {
            throw new EntityNotFoundException("Livre non trouvé.");
        }
        Livre livre = existingLivre.get();
        livre.setTitre(livreDTO.getTitre());
        livre.setGenre(livreDTO.getGenre());

        Auteur auteur = auteurRepository.findById(livreDTO.getIdAuteur())
                .orElseThrow(() -> new EntityNotFoundException("Auteur non trouvé."));
        livre.setAuteur(auteur);

        Livre updatedLivre = livreRepository.save(livre);

        return new LivreDTO(updatedLivre.getId(), updatedLivre.getTitre(), updatedLivre.getGenre(), updatedLivre.getAuteur().getId());
    }

    public LivreDTO createLivre(LivreDTO livreDTO) {
        Auteur auteur = auteurRepository.findById(livreDTO.getIdAuteur())
                .orElseThrow(() -> new EntityNotFoundException("Auteur non trouvé."));

        Livre livre = new Livre();
        livre.setTitre(livreDTO.getTitre());
        livre.setGenre(livreDTO.getGenre());
        livre.setAuteur(auteur);

        Livre savedLivre = livreRepository.save(livre);

        return new LivreDTO(savedLivre.getId(), savedLivre.getTitre(), savedLivre.getGenre(), savedLivre.getAuteur().getId());
    }

    public LivreDTO getLivreById(Long id) {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livre non trouvé."));

        return new LivreDTO(livre.getId(), livre.getTitre(), livre.getGenre(), livre.getAuteur().getId());
    }

}
