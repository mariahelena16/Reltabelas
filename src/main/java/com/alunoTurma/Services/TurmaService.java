package com.alunoTurma.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.alunoTurma.Entities.Turma;
import com.alunoTurma.Repositories.TurmaRepository;

@Service
public class TurmaService {

	final private TurmaRepository turmaRepository;

	public TurmaService(TurmaRepository turmaRepository) {
		this.turmaRepository = turmaRepository;
	}

	public List<Turma> buscarTodasTurmas() {
		return turmaRepository.findAll();
	}

	public Turma buscarTurmaPorId(Long id) {
		Optional<Turma> turma = turmaRepository.findById(id);
		return turma.orElse(null);
	}

	public Turma salvarTurma(Turma atTurma) {
		return turmaRepository.save(atTurma);
	}

	public Turma atualizarTurma(Long id, Turma atTurma) {
		Optional<Turma> exeTurma = turmaRepository.findById(id);
		if (exeTurma.isPresent()) {
			atTurma.setId(id);
			return turmaRepository.save(atTurma);
		} else {
			return null;
		}
	}

	public Boolean apagarTurma(Long id) {
		Optional<Turma> exeTurma = turmaRepository.findById(id);
		if (exeTurma.isPresent()) {
			turmaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}