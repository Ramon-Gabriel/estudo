package com.trabalho.demo.service;

import com.trabalho.demo.entity.AcessorioEntity;
import com.trabalho.demo.repository.AcessorioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcessorioService {

    private final AcessorioRepository acessorioRepository;

    public AcessorioService(AcessorioRepository acessorioRepository){
        this.acessorioRepository = acessorioRepository;
    }

    public List<AcessorioEntity> mostrarAcessorios(){
        return acessorioRepository.findAll();
    }

    public AcessorioEntity buscarAcessorios(Long id){
        return acessorioRepository.findById(id).orElse(null);
    }

    public void deletarAcessorios(Long id){
        acessorioRepository.deleteById(id);
    }

    public AcessorioEntity salvarAcessorios(AcessorioEntity acessorioEntity){
        return acessorioRepository.save(acessorioEntity);
    }
}