package br.com.carstore.controller;

import br.com.carstore.model.Pessoa;
import br.com.carstore.service.PessoaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pessoa> listar() { return service.listarTodos(); }

    @GetMapping("/{id}")
    public Pessoa buscar(@PathVariable Long id) { return service.buscarPorId(id); }

    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) { return service.salvar(pessoa); }

    @PutMapping("/{id}")
    public Pessoa atualizar(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        return service.atualizar(id, pessoa);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { service.deletar(id); }
}
