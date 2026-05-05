package com.douglas.dao;


import com.tutor.entity.Carro;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CarroDAO {

    private final EntityManager em;

    public CarroDAO(EntityManager em) {
        this.em = em;
    }

    public void salvar(Carro carro) {
        em.persist(carro);
    }

    public Carro buscarPorId(Long id) {
        return em.find(Carro.class, id);
    }

    public List<Carro> listarTodos() {
        return em.createQuery("SELECT c FROM Carro c", Carro.class).getResultList();
    }
}