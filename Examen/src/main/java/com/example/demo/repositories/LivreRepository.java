package com.example.demo.repositories;

import com.example.demo.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LivreRepository extends JpaRepository<Livre, Long> {
    Optional<Livre> findById(Long id);
    void deleteById(Long id);
}
