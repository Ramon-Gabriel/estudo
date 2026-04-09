package com.trabalho.demo.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class VeiculoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;
    private int anoFabricacao;
    private String placa;

    @OneToMany(mappedBy = "veiculoEntity", cascade = CascadeType.ALL)
    private List<AcessorioEntity> acessorioEntity;

    public VeiculoEntity() {}

    public VeiculoEntity(String modelo, int anoFabricacao, String placa) {
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.placa = placa;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(int anoFabricacao) { this.anoFabricacao = anoFabricacao; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public List<AcessorioEntity> getAcessorioEntity() { return acessorioEntity; }
    public void setAcessorioEntity(List<AcessorioEntity> acessorioEntity) {
        this.acessorioEntity = acessorioEntity;

        // 🔥 AQUI É O IMPORTANTE
        if (acessorioEntity != null) {
            for (AcessorioEntity a : acessorioEntity) {
                a.setVeiculoEntity(this);
            }
        }
    }
}