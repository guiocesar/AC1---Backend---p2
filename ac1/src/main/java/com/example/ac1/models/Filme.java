package com.example.ac1.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private Integer duracao;

    @ManyToOne
    @JoinColumn(name = "diretor_id")
    @ToString.Exclude
    private Diretor diretor;

    public Filme(String titulo, Integer duracao, Diretor diretor) {
        this.titulo = titulo;
        this.duracao = duracao;
        this.diretor = diretor;
    }
}
