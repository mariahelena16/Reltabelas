package com.alunoTurma.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.alunoTurma.Entities.Aluno;
import com.alunoTurma.Repositories.AlunoRepository;

@Service
public class AlunoService {

    final private AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> buscarTodosAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno buscarAlunoPorId(Long id) {
        Optional<Aluno> aluno = alunoRepository.findById(id);
        return aluno.orElse(null);
    }

    public Aluno salvarAluno(Aluno atAluno) {
        return alunoRepository.save(atAluno);
    }

    public Aluno atualizarAluno(Long id, Aluno atAluno) {
        Optional<Aluno> exeAluno = alunoRepository.findById(id);
        if (exeAluno.isPresent()) {
            atAluno.setId(id); 
            return alunoRepository.save(atAluno);
        } else {
            return null;
        }
    }

    public Boolean apagarAluno(Long id) {
        Optional<Aluno> exeAluno = alunoRepository.findById(id);
        if (exeAluno.isPresent()) {
            alunoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}