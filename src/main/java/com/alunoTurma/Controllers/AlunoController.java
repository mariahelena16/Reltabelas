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

import com.alunoTurma.Entities.Aluno;
import com.alunoTurma.Services.AlunoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

   @Autowired
   private AlunoService alunoService;

   public AlunoController(AlunoService alunoService) {
       this.alunoService = alunoService;
   }

   @GetMapping("/{id}")
   public ResponseEntity<Aluno> buscarAlunoPorId(@PathVariable Long id) {
       Aluno aluno = alunoService.buscarAlunoPorId(id);
       if (aluno != null) {
           return ResponseEntity.ok(aluno);
       } else {
           return ResponseEntity.notFound().build();
       }
   }

   @GetMapping("/")
   public ResponseEntity<List<Aluno>> buscarTodosAlunos() {
       List<Aluno> alunos = alunoService.buscarTodosAlunos();
       return ResponseEntity.ok(alunos);
   }

   @PostMapping("/")
   public ResponseEntity<Aluno> salvarAluno(@RequestBody @Valid Aluno aluno) {
       Aluno salvoAluno = alunoService.salvarAluno(aluno);
       return ResponseEntity.status(HttpStatus.CREATED).body(salvoAluno);
   }

   @PutMapping("/{id}")
   public ResponseEntity<Aluno> atualizarAluno(@PathVariable Long id, @RequestBody @Valid Aluno aluno) {
       Aluno atualizaAluno = alunoService.atualizarAluno(id, aluno);
       if (atualizaAluno != null) {
           return ResponseEntity.ok(atualizaAluno);
       } else {
           return ResponseEntity.notFound().build();
       }
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<Void> apagarAluno(@PathVariable Long id) {
       boolean apagar = alunoService.apagarAluno(id);
       if (apagar) {
           return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
       } else {
           return ResponseEntity.notFound().build();
       }
   }
}
