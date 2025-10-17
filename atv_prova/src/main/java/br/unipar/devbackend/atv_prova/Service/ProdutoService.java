package br.unipar.devbackend.atv_prova.Service;

import br.unipar.devbackend.atv_prova.Model.Produto;
import br.unipar.devbackend.atv_prova.Repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Id;
import jakarta.transaction.Transactional;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto gravar(Produto produto) {
        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(()
                -> new ExpressionException("Não achei" + id));
    }

    public Produto atualizar(Long id, Produto produto) {
        produto = this.buscarPorId(id);
        produto.setNome(produto.getNome());
        produto.setPreco(produto.getPreco());
        return repository.save(produto);
    }
    @Transactional
    public void remover(Long id) {
        if (!repository.existsById(id))
            throw new EntityNotFoundException("Não achei"+id);
        repository.deleteById(id);
    }
}
