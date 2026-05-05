package com.douglas.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "carro")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "modelo", nullable = false, length = 100)
    private String modelo;

    @Column(name = "ano")
    private Integer ano;

    @Column(name = "preco")
    private Double preco;

    // -------------------------------------------------------
    // RELACIONAMENTO 1: ManyToOne com Marca
    // Muitos carros pertencem a UMA marca
    // @JoinColumn cria a coluna "marca_id" nesta tabela
    // -------------------------------------------------------
    @ManyToOne
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    // -------------------------------------------------------
    // RELACIONAMENTO 2: OneToOne com FichaTecnica
    // Um carro tem UMA ficha técnica
    // mappedBy = campo "carro" dentro de FichaTecnica
    // -------------------------------------------------------
    @OneToOne(mappedBy = "carro", cascade = CascadeType.ALL)
    private FichaTecnica fichaTecnica;

    // -------------------------------------------------------
    // RELACIONAMENTO 3: ManyToMany com Acessorio
    // Um carro tem MUITOS acessórios
    // Um acessório pertence a MUITOS carros
    // O JPA vai criar a tabela intermediária "carro_acessorio"
    // -------------------------------------------------------
    @ManyToMany
    @JoinTable(
        name = "carro_acessorio",           // tabela intermediária
        joinColumns = @JoinColumn(name = "carro_id"),
        inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private List<Acessorio> acessorios;

    // --- Construtores ---

    public Carro() {}

    public Carro(String modelo, Integer ano, Double preco, Marca marca) {
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
        this.marca = marca;
    }

    // --- Getters e Setters ---

    public Long getId() { return id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public Double getPreco() { return preco; }
    public void setPreco(Double preco) { this.preco = preco; }

    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }

    public FichaTecnica getFichaTecnica() { return fichaTecnica; }
    public void setFichaTecnica(FichaTecnica fichaTecnica) { this.fichaTecnica = fichaTecnica; }

    public List<Acessorio> getAcessorios() { return acessorios; }
    public void setAcessorios(List<Acessorio> acessorios) { this.acessorios = acessorios; }
}