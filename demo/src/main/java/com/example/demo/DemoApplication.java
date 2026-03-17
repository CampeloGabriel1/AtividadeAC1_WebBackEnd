package com.example.demo;

import com.example.demo.models.Aluno;
import com.example.demo.models.Curso;
import com.example.demo.repositories.AlunoRepository;
import com.example.demo.repositories.CursoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(@Autowired CursoRepository cursoRepository, @Autowired AlunoRepository alunoRepository) {
		return args -> {
			System.out.println("=== Inserindo cursos e alunos ===");
			Curso curso1 = new Curso("Psicologia");
			Curso curso2 = new Curso("Ciência da Computação");
			cursoRepository.inserir(curso1);
			cursoRepository.inserir(curso2);

			alunoRepository.inserir(new Aluno("Gabriel Campelo", 2022, curso1));
			alunoRepository.inserir(new Aluno("Kaue Felipe Tiburcio", 2023, curso2));

			System.out.println("=== Cursos cadastrados ===");
			cursoRepository.selecionarTodos().forEach(curso -> {
				System.out.println(curso.getId() + " - " + curso.getNome());
			});

			System.out.println("=== Alunos cadastrados ===");
			alunoRepository.selecionarTodos().forEach(aluno -> {
				System.out.println(aluno.getId() + " - " + aluno.getNome() + " (" + aluno.getAnoIngresso() + ") - Curso: " + aluno.getCurso().getNome());
			});
		};
	}
}

