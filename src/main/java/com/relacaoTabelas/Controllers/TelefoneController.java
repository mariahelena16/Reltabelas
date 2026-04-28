package com.relacaoTabelas.Controllers;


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

import com.relacaoTabelas.Entities.Telefone;
import com.relacaoTabelas.Services.TelefoneService;

@RestController
@RequestMapping("/telefone")
public class TelefoneController {

	@Autowired
	private TelefoneService telefoneService;

	public TelefoneController(TelefoneService telefoneService) {
		this.telefoneService = telefoneService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Telefone> buscarTelefoneId(@PathVariable Long id) {
		Telefone telefone = telefoneService.buscarTelefonePorId(id);
		if (telefone != null) {
			return ResponseEntity.ok(telefone);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Telefone>> buscarTodosTelefones() {
		List<Telefone> telefones = telefoneService.buscarTodosTelefones();
		return ResponseEntity.ok(telefones);
	}

	@PostMapping("/")
	public ResponseEntity<Telefone> salvarTelefone(@RequestBody Telefone telefone) {
		Telefone salvaTelefone = telefoneService.salvarTelefone(telefone);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaTelefone);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Telefone> alterarTelefone(@PathVariable Long id, @RequestBody Telefone telefone) {
		Telefone atualizaTelefone = telefoneService.atualizarTelefone(id, telefone);
		if (atualizaTelefone != null) {
			return ResponseEntity.ok(atualizaTelefone);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Telefone> apagarTelefone(@PathVariable Long id) {
		boolean apagar = telefoneService.apagarTelefone(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}