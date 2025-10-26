package br.com.carstore.model;

import jakarta.persistence.*;
import lombok.Data;
// teste
@Entity
@Data
public class Pessoa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
}
