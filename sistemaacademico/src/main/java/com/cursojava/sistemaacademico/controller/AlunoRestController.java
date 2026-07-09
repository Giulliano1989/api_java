package com.cursojava.sistemaacademico.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

import com.cursojava.sistemaacademico.model.Aluno;
import com.cursojava.sistemaacademico.model.Nota;
import com.cursojava.sistemaacademico.service.AlunoService;

@RestController
@RequestMapping("/api/alunos")
public class AlunoRestController {

    private final AlunoService alunoService;

    public AlunoRestController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public List<Aluno> listar() {
        return alunoService.listarTodos();

    }

    @GetMapping("/{id}")
    public Aluno buscarPorId(@PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }

    // Listar as notas de um aluno.

    @GetMapping("{id}/notas")

    public List<Nota> ListarNotas(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno == null) {
            return List.of();
        }

        return aluno.getNotas();
    }

    @GetMapping("{id}/media")
    public Map<String, Object> consultarMedia(@PathVariable Long id) {
        Aluno aluno = alunoService.buscarPorId(id);

        if (aluno == null) {
            return Map.of("erro", "Aluno não encontrado");
        }

        return Map.of("nome ", aluno.getNome(),
                "media ", aluno.getMedia(),
                "situacao ", aluno.getSituacao());
    }

    // /alunos esta configurado com um @Controller por isso vai retonar html e
    // /api/aluno esta com um @RestController e vai retornar Json.

    @GetMapping("/api/alunos/quantidade")
    public Map<String, Object> quantidadeAlunos() {
        List<Aluno> alunos = alunoService.listarTodos();

        return Map.of("quantidade", alunos.size());

    }

    @GetMapping("/api/alunos/nomes")

    public Map<String, Object> listarNomes() {
        List<Aluno> alunos = alunoService.listarTodos();

        return Map.of("nome", alunoService.listarTodos());
    }

}
