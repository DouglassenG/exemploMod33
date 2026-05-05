package com.douglas.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity                        // diz ao JPA que esta classe vira uma tabela
@Table(name = "marca")         // nome da tabela no banco
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto incremento
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "pais_origem", length = 60)
    private String paisOrigem;

    // Uma Marca tem MUITOS Carros (lado "um" do ManyToOne)
    // mappedBy = nome do campo em Carro que faz referência a Marca
    @OneToMany(mappedBy = "marca", cascade = CascadeType.ALL)
    private List<Carro> carros;

    // --- Construtores ---

    public Marca() {}

    public Marca(String nome, String paisOrigem) {
        this.nome = nome;
        this.paisOrigem = paisOrigem;
    }

    // --- Getters e Setters ---

    public Long getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPaisOrigem() { return paisOrigem; }
    public void setPaisOrigem(String paisOrigem) { this.paisOrigem = paisOrigem; }

    public List<Carro> getCarros() { return carros; }
    public void setCarros(List<Carro> carros) { this.carros = carros; }
}
