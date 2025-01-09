package com.example.demo.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class LivreDTO {
    private Long id;
    private String titre;
    private String genre;
    private Long idAuteur;
}
