package com.douglas;

import com.douglas.dao.CarroDAO;
import com.douglas.entity.*;
import jakarta.persistence.*;

import java.util.ArrayList;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory factory = Persistence.createEntityManagerFactory("concessionaria-pu");
        EntityManager em = factory.createEntityManager();
        CarroDAO carroDAO = new CarroDAO(em);

        em.getTransaction().begin();

        // 1. Cria a Marca
        Marca toyota = new Marca("Toyota", "Japão");
        em.persist(toyota);

        // 2. Cria os Acessórios
        Acessorio arCondicionado = new Acessorio("Ar Condicionado");
        Acessorio tetoSolar = new Acessorio("Teto Solar");
        em.persist(arCondicionado);
        em.persist(tetoSolar);

        // 3. Cria o Carro (ManyToOne com Marca)
        Carro corolla = new Carro("Corolla", 2024, 145000.0, toyota);
        corolla.setAcessorios(new ArrayList<>(List.of(arCondicionado, tetoSolar)));// ManyToMany
        carroDAO.salvar(corolla);

        // 4. Cria a FichaTecnica (OneToOne com Carro)
        FichaTecnica ficha = new FichaTecnica(177, "Híbrido", "CVT");
        ficha.setCarro(corolla);
        em.persist(ficha);

        em.getTransaction().commit();

        // 5. Busca e exibe
        Carro encontrado = carroDAO.buscarPorId(corolla.getId());
        System.out.println("Carro: " + encontrado.getModelo());
        System.out.println("Marca: " + encontrado.getMarca().getNome());
        System.out.println("Potência: " + encontrado.getFichaTecnica().getPotenciaCv() + "cv");
        encontrado.getAcessorios().forEach(a -> System.out.println("Acessório: " + a.getDescricao()));

        em.close();
        factory.close();
    }
}