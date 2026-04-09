package com.trabalho.demo.controller;

import com.trabalho.demo.entity.VeiculoEntity;
import com.trabalho.demo.service.VeiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin(origins = "*")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService){
        this.veiculoService = veiculoService;
    }

    @GetMapping
    public List<VeiculoEntity> listar(){
        return veiculoService.mostrarVeiculos();
    }

    @GetMapping("/{id}")
    public VeiculoEntity buscar(@PathVariable Long id){
        return veiculoService.buscarVeiculos(id);
    }

    @PostMapping
    public VeiculoEntity cadastrar(@RequestBody VeiculoEntity veiculoEntity){
        return veiculoService.salvarVeiculos(veiculoEntity);
    }

    @PutMapping("/{id}")
    public VeiculoEntity atualizar(@PathVariable Long id, @RequestBody VeiculoEntity veiculoEntity){
        veiculoEntity.setId(id);
        return veiculoService.salvarVeiculos(veiculoEntity);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        veiculoService.deletarVeiculo(id);
    }
}