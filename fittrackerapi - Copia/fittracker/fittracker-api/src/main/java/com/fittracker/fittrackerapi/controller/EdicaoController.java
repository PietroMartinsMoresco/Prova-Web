package com.fittracker.fittrackerapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fittracker.fittrackerapi.model.Edicao;
import com.fittracker.fittrackerapi.service.EdicaoService;
import com.fittracker.fittrackerapi.service.EdicaoService;

@RestController
@RequestMapping("/edicoes")
public class EdicaoController {

    private final EdicaoService service;

    public EdicaoController(EdicaoService service) {
        this.service = service;
    }

    // LISTAR TODOS OS PEDIDOS
    @GetMapping
    public List<Edicao> listAll() {
        return service.listAll();
    }

    // CRIAR NOVO PEDIDO
    @PostMapping
    public Edicao create(@RequestBody Edicao edicao) {
        return service.create(edicao);
    }

    // ATUALIZAR DADOS DO PEDIDO
    @PutMapping("/{id}")
    public Edicao update(@PathVariable Long id, @RequestBody Edicao newEdicao) {
        return service.updateEdicao(id, newEdicao);
    }

    // ATUALIZAR SOMENTE OS PRODUTOS DO PEDIDO
    @PutMapping("/{id}/treinos")
    public Edicao updateTreinos(@PathVariable Long id, @RequestBody List<Long> treinoIds) {
        return service.updateTreinos(id, treinoIds);
    }

    // DELETAR PEDIDO
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

