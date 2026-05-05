package com.douglas.entity;

package com.tutor.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "acessorio")
public class Acessorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "descricao", nullable = false, length = 100)
    private String descricao;

    // Lado "inverso" do ManyToMany — mappedBy aponta pro campo em Carro
    @ManyToMany(mappedBy = "acessorios")
    private List<Carro> carros;

    // --- Construtores ---

    public Acessorio() {}

    public Acessorio(String descricao) {
        this.descricao = descricao;
    }

    // --- Getters e Setters ---

    public Long getId() { return id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Carro> getCarros() { return carros; }
    public void setCarros(List<Carro> carros) { this.carros = carros; }
}
