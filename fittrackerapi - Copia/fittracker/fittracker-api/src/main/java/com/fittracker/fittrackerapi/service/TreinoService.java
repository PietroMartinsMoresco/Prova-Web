package com.fittracker.fittrackerapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fittracker.fittrackerapi.model.Treino;
import com.fittracker.fittrackerapi.repository.TreinoRepository;
import com.fittracker.fittrackerapi.repository.TreinoRepository;

@Service
public class TreinoService {

    private final TreinoRepository repo;

    public TreinoService(TreinoRepository repo) {
        this.repo = repo;
    }

    public List<Treino> listAll() {
        return repo.findAll();
    }

    public Treino add(Treino p) {
        return repo.save(p);
    }

    public Treino getById(Long id) {
        return repo.findById(id).orElse(null);
    }
}