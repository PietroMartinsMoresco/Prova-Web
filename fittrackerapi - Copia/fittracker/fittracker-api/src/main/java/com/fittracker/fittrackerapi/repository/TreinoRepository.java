package com.fittracker.fittrackerapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fittracker.fittrackerapi.model.Treino;

public interface TreinoRepository extends JpaRepository<Treino, Long> {
}