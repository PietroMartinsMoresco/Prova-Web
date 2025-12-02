package com.fittracker.fittrackerapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fittracker.fittrackerapi.model.Treino;
import com.fittracker.fittrackerapi.service.TreinoService;
import com.fittracker.fittrackerapi.service.TreinoService;

@RestController
@RequestMapping("/treinos")
public class TreinoController {

    private final TreinoService service;

    public TreinoController(TreinoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Treino> listAll() {
        return service.listAll();
    }

    @PostMapping
    public Treino add(@RequestBody Treino p) {
        return service.add(p);
    }

    @GetMapping("/{id}")
    public Treino get(@PathVariable Long id) {
        return service.getById(id);
    }
}