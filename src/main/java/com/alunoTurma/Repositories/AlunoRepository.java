package com.alunoTurma.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import com.alunoTurma.Entities.Aluno;


public interface AlunoRepository extends JpaRepository<Aluno, Long> {}

