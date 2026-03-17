package com.example.demo.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Aluno;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class AlunoRepository{
    
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Aluno inserir(Aluno aluno) {
        entityManager.merge(aluno);
        return aluno;
    }

    @Transactional
    public Aluno editar(Aluno aluno) {
        return entityManager.merge(aluno);
    }

    @Transactional
    public void excluir(Long id) {
        Aluno aluno = entityManager.find(Aluno.class, id);
        if (aluno != null) {
            entityManager.remove(aluno);
        }
    }

    public List<Aluno> selecionarTodos() {
        return entityManager.createQuery("SELECT a FROM Aluno a", Aluno.class).getResultList();
    }

  public Aluno buscarPorId(Long id) {
        return entityManager.find(Aluno.class, id);
    }


}

