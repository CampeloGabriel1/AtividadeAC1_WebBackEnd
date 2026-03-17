package com.example.demo.repositories;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Curso;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class CursoRepository {

    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Curso inserir(Curso curso) {
        entityManager.persist(curso);
        return curso;
    }

    @Transactional
    public Curso editar(Curso curso) {
        return entityManager.merge(curso);
    }

    @Transactional
    public void excluir(Long id) {
        Curso curso = entityManager.find(Curso.class, id);
        if (curso != null) {
            entityManager.remove(curso);
        }
    }

    public List<Curso> selecionarTodos()  {
        return entityManager.createQuery("SELECT c FROM Curso c", Curso.class).getResultList();
    }

    public Curso buscarPorId(Long id) {
        return entityManager.find(Curso.class, id);
    }

}

