package com.douglas.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ficha_tecnica")
public class FichaTecnica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "potencia_cv")
    private Integer potenciaCv;

    @Column(name = "combustivel", length = 30)
    private String combustivel;

    @Column(name = "cambio", length = 30)
    private String cambio;

    // Lado "filho" do OneToOne: esta tabela vai ter a coluna carro_id
    @OneToOne
    @JoinColumn(name = "carro_id", nullable = false, unique = true)
    private Carro carro;

    // --- Construtores ---

    public FichaTecnica() {}

    public FichaTecnica(Integer potenciaCv, String combustivel, String cambio) {
        this.potenciaCv = potenciaCv;
        this.combustivel = combustivel;
        this.cambio = cambio;
    }

    // --- Getters e Setters ---

    public Long getId() { return id; }

    public Integer getPotenciaCv() { return potenciaCv; }
    public void setPotenciaCv(Integer potenciaCv) { this.potenciaCv = potenciaCv; }

    public String getCombustivel() { return combustivel; }
    public void setCombustivel(String combustivel) { this.combustivel = combustivel; }

    public String getCambio() { return cambio; }
    public void setCambio(String cambio) { this.cambio = cambio; }

    public Carro getCarro() { return carro; }
    public void setCarro(Carro carro) { this.carro = carro; }