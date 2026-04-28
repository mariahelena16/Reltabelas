package com.relacaoTabelas.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.relacaoTabelas.Entities.Telefone;
import com.relacaoTabelas.Repositories.TelefoneRepository;

@Service
public class TelefoneService {

	final private TelefoneRepository telefoneRepository;

	public TelefoneService(TelefoneRepository telefoneRepository) {
		this.telefoneRepository = telefoneRepository;
	}

	public List<Telefone> buscarTodosTelefones() {
		return telefoneRepository.findAll();
	}

	public Telefone buscarTelefonePorId(Long id) {
		Optional<Telefone> telefone = telefoneRepository.findById(id);
		return telefone.orElse(null);
	}

	public Telefone salvarTelefone(Telefone atTelefone) {
		return telefoneRepository.save(atTelefone);
	}

	public Telefone atualizarTelefone(Long id, Telefone atTelefone) {
		Optional<Telefone> exeTelefone = telefoneRepository.findById(id);
		if (exeTelefone.isPresent()) {
			atTelefone.setId(id);
			return telefoneRepository.save(atTelefone);
		} else {
			return null;
		}
	}

	public Boolean apagarTelefone(Long id) {
		Optional<Telefone> exeTelefone = telefoneRepository.findById(id);
		if (exeTelefone.isPresent()) {
			telefoneRepository.deleteById(id);
			return true;
		}
		return false;
	}}