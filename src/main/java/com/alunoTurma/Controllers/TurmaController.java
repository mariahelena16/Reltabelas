package com.alunoTurma.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alunoTurma.Entities.Turma;
import com.alunoTurma.Services.TurmaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/turma")
public class TurmaController {

	@Autowired
	private TurmaService turmaService;

	public TurmaController(TurmaService turmaService) {
		this.turmaService = turmaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Turma> buscarTurmaPorId(@PathVariable Long id) {
		Turma turma = turmaService.buscarTurmaPorId(id);
		if (turma != null) {
			return ResponseEntity.ok(turma);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Turma>> buscarTodasTurmas() {
		List<Turma> turmas = turmaService.buscarTodasTurmas();
		return ResponseEntity.ok(turmas);
	}

	@PostMapping("/")
	public ResponseEntity<Turma> salvarTurma(@RequestBody @Valid Turma turma) {
		Turma salvaTurma = turmaService.salvarTurma(turma);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaTurma);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Turma> atualizarTurma(@PathVariable Long id, @RequestBody @Valid Turma turma) {
		Turma atualizaTurma = turmaService.atualizarTurma(id, turma);
		if (atualizaTurma != null) {
			return ResponseEntity.ok(atualizaTurma);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagarTurma(@PathVariable Long id) {
		boolean apagar = turmaService.apagarTurma(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}