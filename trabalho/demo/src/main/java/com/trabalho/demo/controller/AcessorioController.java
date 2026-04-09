package com.trabalho.demo.controller;

import com.trabalho.demo.entity.AcessorioEntity;
import com.trabalho.demo.service.AcessorioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/acessorios")
@CrossOrigin(origins = "*")
public class AcessorioController {

    private final AcessorioService acessorioService;

    public AcessorioController(AcessorioService acessorioService){
        this.acessorioService = acessorioService;
    }

    @GetMapping
    public List<AcessorioEntity> listar(){
        return acessorioService.mostrarAcessorios();
    }

    @GetMapping("/{id}")
    public AcessorioEntity buscar(@PathVariable Long id){
        return acessorioService.buscarAcessorios(id);
    }

    @PostMapping
    public AcessorioEntity cadastrar(@RequestBody AcessorioEntity acessorioEntity){
        return acessorioService.salvarAcessorios(acessorioEntity);
    }

    @PutMapping("/{id}")
    public AcessorioEntity atualizar(@PathVariable Long id, @RequestBody AcessorioEntity acessorioEntity){
        acessorioEntity.setId(id);
        return acessorioService.salvarAcessorios(acessorioEntity);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        acessorioService.deletarAcessorios(id);
    }
}