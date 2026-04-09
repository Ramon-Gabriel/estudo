package com.trabalho.demo.entity;

import jakarta.persistence.*;

@Entity
public class AcessorioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne
    @JoinColumn(name = "veiculo_id")
    @JsonIgnore
    private VeiculoEntity veiculoEntity;

    public AcessorioEntity() {}

    public AcessorioEntity(String nome) {
        this.nome = nome;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public VeiculoEntity getVeiculoEntity() { return veiculoEntity; }
    public void setVeiculoEntity(VeiculoEntity veiculoEntity) {
        this.veiculoEntity = veiculoEntity;
    }
}