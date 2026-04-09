package com.trabalho.demo.service;

import com.trabalho.demo.entity.VeiculoEntity;
import com.trabalho.demo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public VeiculoService(VeiculoRepository veiculoRepository){
        this.veiculoRepository = veiculoRepository;
    }

    public List<VeiculoEntity> mostrarVeiculos(){
        return veiculoRepository.findAll();
    }

    public VeiculoEntity buscarVeiculos(Long id){
        return veiculoRepository.findById(id).orElse(null);
    }

    public void deletarVeiculo(Long id){
        veiculoRepository.deleteById(id);
    }

    public VeiculoEntity salvarVeiculos(VeiculoEntity veiculoEntity){
	veiculoEntity.setId(id);
        return veiculoRepository.save(veiculoEntity);
    }
}
