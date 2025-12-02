package com.fittracker.fittrackerapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fittracker.fittrackerapi.model.Edicao;

public interface EdicaoRepository extends JpaRepository<Edicao, Long> {
}
