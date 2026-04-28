package com.relacaoTabelas.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.relacaoTabelas.Entities.Telefone;

@Repository
public interface TelefoneRepository extends JpaRepository<Telefone, Long> {}

