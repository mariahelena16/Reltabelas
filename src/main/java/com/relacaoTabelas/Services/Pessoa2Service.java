package com.relacaoTabelas.Services;



import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.relacaoTabelas.Entities.Pessoa2;
import com.relacaoTabelas.Repositories.Pessoa2Repository;

@Service
public class Pessoa2Service {

	final private Pessoa2Repository pessoa2Repository;

	public Pessoa2Service(Pessoa2Repository pessoa2Repository) {
		this.pessoa2Repository = pessoa2Repository;
	}

	public List<Pessoa2> buscarTodasPessoas() {
		return pessoa2Repository.findAll();
	}

	public Pessoa2 buscarPessoasPorId(Long id) {
		Optional<Pessoa2> pessoa2 = pessoa2Repository.findById(id);
		return pessoa2.orElse(null);
	}

	public Pessoa2 salvarPessoa(Pessoa2 atPessoa2) {
		return pessoa2Repository.save(atPessoa2);
	}

	public Pessoa2 atualizarPessoa(Long id, Pessoa2 atPessoa2) {
		Optional<Pessoa2> exePessoa2 = pessoa2Repository.findById(id);
		if (exePessoa2.isPresent()) {
			atPessoa2.setId(id);
			return pessoa2Repository.save(atPessoa2);
		} else {
			return null;
		}
	}

	public Boolean apagarPessoa(Long id) {
		Optional<Pessoa2> exePessoa2 = pessoa2Repository.findById(id);
		if (exePessoa2.isPresent()) {
			pessoa2Repository.deleteById(id);
			return true;
		}
		return false;
	}
	

}

