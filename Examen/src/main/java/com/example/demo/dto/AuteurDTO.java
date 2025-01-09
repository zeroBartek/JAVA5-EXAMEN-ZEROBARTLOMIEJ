package com.example.demo.dto;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Setter
@Getter
public class AuteurDTO {
    private Long id;
    private String nom;
    private String prenom;
    private List<Long> livresIDs;

}
