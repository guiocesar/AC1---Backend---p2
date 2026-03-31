package com.example.ac1;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.Diretor;
import com.example.ac1.repository.DiretorRepository;
import com.example.ac1.models.Filme;
import com.example.ac1.repository.FilmeRepository;

@SpringBootApplication
public class Ac1Application {

    public static void main(String[] args) {
        SpringApplication.run(Ac1Application.class, args);
    }

    @Bean
    public CommandLineRunner run(DiretorRepository diretorRepository, FilmeRepository filmeRepository) {
        return args -> {

            System.out.println("------------XD-----------");
            System.out.println("INSERINDO NO BANCO DE DADOS");

            Diretor diretor1 = new Diretor("Quentin Tarantino");
            Diretor diretor2 = new Diretor("Christopher Nolan");
            Diretor diretor3 = new Diretor("Steven Spielberg");

            diretorRepository.saveAll(Arrays.asList(diretor1, diretor2, diretor3));

            Filme filme1 = new Filme("Uma noite em hollywood", 169, diretor1);
            Filme filme2 = new Filme("A Origem", 148, diretor1);
            Filme filme3 = new Filme("Batman cavaleiro das trevas", 154, diretor2);
            Filme filme4 = new Filme("Kill Bil", 111, diretor2);
            Filme filme5 = new Filme("A Odisseia", 149, diretor2);
            Filme filme6 = new Filme("Jurassic Park", 119, diretor3);
            Filme filme7 = new Filme("Indiana Jones", 90, diretor3);

            filmeRepository.saveAll(Arrays.asList(filme1, filme2, filme3, filme4, filme5, filme6, filme7));

            System.out.println("DADOS INSERIDOS");
            System.out.println("\n");

            System.out.println("TESTES DE FILMES");

            System.out.println("\n- Filmes com uma duracao => 150 min:");
            List<Filme> filmesLongos = filmeRepository.findByDuracaoGreaterThan(150);
            filmesLongos.forEach(f -> System.out.println(" -> " + f.getTitulo() + " (" + f.getDuracao() + " min)"));

            System.out.println("\n- Filmes com duração <= a 149 min:");
            List<Filme> filmesCurtos = filmeRepository.findByDuracaoLessThanEqual(149);
            filmesCurtos.forEach(f -> System.out.println(" -> " + f.getTitulo() + " (" + f.getDuracao() + " min)"));

            System.out.println("\n- Filmes com nome começando com a letra 'A':");
            List<Filme> filmesLetraA = filmeRepository.findByTituloStartingWith("A");
            filmesLetraA.forEach(f -> System.out.println(" -> " + f.getTitulo()));

            System.out.println("\n");

            System.out.println("TESTES DE DIRETORES");

            System.out.println("\n- Diretores que tem o nome de 'Quentin':");
            List<Diretor> diretoresQ = diretorRepository.findByNomeStartingWith("Quentin");
            diretoresQ.forEach(d -> System.out.println(" -> " + d.getNome()));

            System.out.println("\n- Diretores pelo ID:");

            diretorRepository.findByIdWithFilmes(diretor3.getId()).ifPresent(d -> {
                System.out.println(" Diretor encontrado: " + d.getNome());
                System.out.println(" Filmes dele:");
                d.getFilmes().forEach(f -> System.out.println(" - " + f.getTitulo()));
            });
        };
    }
}
