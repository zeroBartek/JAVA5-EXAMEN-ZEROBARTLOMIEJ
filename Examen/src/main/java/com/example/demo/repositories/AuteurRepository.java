package com.example.demo.repositories;

import com.example.demo.entities.Auteur;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface AuteurRepository extends JpaRepository<Auteur, Long> {
    Optional<Auteur> findById(Long id);

}
