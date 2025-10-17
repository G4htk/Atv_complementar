package br.unipar.devbackend.atv_prova.Controller;

import br.unipar.devbackend.atv_prova.Model.Produto;
import br.unipar.devbackend.atv_prova.Repository.ProdutoRepository;
import br.unipar.devbackend.atv_prova.Service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoRepository produtoRepository;
    private ProdutoService produtoService;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<Produto> gravar(@RequestBody Produto produto) {
        Produto produtoNovo = produtoRepository.save(produto);
        return ResponseEntity.ok(produtoNovo);
    }

    @GetMapping()
    public List<Produto> listar(@RequestParam(required = false) String nome) {
        return produtoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);
        return ResponseEntity.ok(produto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id,
                                             @RequestBody Produto produto) {
        Produto produtoUpdate = produtoService.atualizar(id, produto);
        return ResponseEntity.ok(produtoUpdate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        produtoService.remover(id);
        return ResponseEntity.noContent().build();
    }

}
