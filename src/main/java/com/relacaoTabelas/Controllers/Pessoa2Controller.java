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

import com.relacaoTabelas.Entities.Pessoa2;
import com.relacaoTabelas.Services.Pessoa2Service;


@RestController
@RequestMapping("/pessoa2")
public class Pessoa2Controller {

	@Autowired
	private Pessoa2Service pessoa2Service;

	public Pessoa2Controller(Pessoa2Service pessoa2Service) {
		this.pessoa2Service = pessoa2Service;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pessoa2> buscarPessoa2Id(@PathVariable Long id) {
		Pessoa2 pessoa = pessoa2Service.buscarPessoasPorId(id);
		if (pessoa != null) {
			return ResponseEntity.ok(pessoa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Pessoa2>> buscarTodasPessoas() {
		List<Pessoa2> pessoas = pessoa2Service.buscarTodasPessoas();
		return ResponseEntity.ok(pessoas);
	}

	@PostMapping("/")
	public ResponseEntity<Pessoa2> salvarPessoa(@RequestBody Pessoa2 pessoa) {
		Pessoa2 salvaPessoa = pessoa2Service.salvarPessoa(pessoa);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaPessoa);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Pessoa2> alterarPessoa(@PathVariable Long id, @RequestBody Pessoa2 pessoa) {
		Pessoa2 atualizaPessoa = pessoa2Service.atualizarPessoa(id, pessoa);
		if (atualizaPessoa != null) {
			return ResponseEntity.ok(atualizaPessoa);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Pessoa2> apagarPessoa(@PathVariable Long id) {
		boolean apagar = pessoa2Service.apagarPessoa(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}