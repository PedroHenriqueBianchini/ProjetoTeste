package br.com.carstore.service;

import br.com.carstore.model.Produto;
import br.com.carstore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listarTodos() { return repository.findAll(); }
    public Produto buscarPorId(Long id) { return repository.findById(id).orElse(null); }
    public Produto salvar(Produto produto) { return repository.save(produto); }
    public Produto atualizar(Long id, Produto produto) {
        if (!repository.existsById(id)) return null;
        produto.setId(id);
        return repository.save(produto);
    }
    public void deletar(Long id) { repository.deleteById(id); }
}
