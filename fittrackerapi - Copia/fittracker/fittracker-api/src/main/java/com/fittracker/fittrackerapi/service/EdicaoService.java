package com.fittracker.fittrackerapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fittracker.fittrackerapi.model.Edicao;
import com.fittracker.fittrackerapi.model.Treino;
import com.fittracker.fittrackerapi.repository.EdicaoRepository;
import com.fittracker.fittrackerapi.repository.TreinoRepository;

@Service
public class EdicaoService {

    private final EdicaoRepository edicaoRepo;
    private final TreinoRepository treinoRepo;

    public EdicaoService(EdicaoRepository edicaoRepo, TreinoRepository treinoRepo) {
        this.edicaoRepo = edicaoRepo;
        this.treinoRepo = treinoRepo;
    }

    // LISTAR TODOS
    public List<Edicao> listAll() {
        return edicaoRepo.findAll();
    }

    // CRIAR
    public Edicao create(Edicao edicao) {
        return edicaoRepo.save(edicao);
    }

    // ATUALIZAR DADOS (cliente)
    public Edicao updateEdicao(Long id, Edicao newData) {
        Edicao edicao = edicaoRepo.findById(id).orElse(null);
        if (edicao == null) return null;

        edicao.setClientName(newData.getClientName());
        return edicaoRepo.save(edicao);
    }

    // ATUALIZAR APENAS PRODUTOS
    public Edicao updateTreinos(Long id, List<Long> treinoIds) {
        Edicao edicao = edicaoRepo.findById(id).orElse(null);
        if (edicao == null) return null;

        List<Treino> treinos = treinoRepo.findAllById(treinoIds);
        edicao.setTreinos(treinos);

        return edicaoRepo.save(edicao);
    }

    // DELETAR
    public void delete(Long id) {
        edicaoRepo.deleteById(id);
    }
}
