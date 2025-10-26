package br.com.carstore.service;

import br.com.carstore.model.Pessoa;
import br.com.carstore.repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {
    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public List<Pessoa> listarTodos() { return repository.findAll(); }
    public Pessoa buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Pessoa salvar(Pessoa pessoa) { return repository.save(pessoa); }
    public Pessoa atualizar(Long id, Pessoa pessoa) {
        if (!repository.existsById(id)) return null;
        pessoa.setId(id);
        return repository.save(pessoa);
    }
    public void deletar(Long id) { repository.deleteById(id); }
}
