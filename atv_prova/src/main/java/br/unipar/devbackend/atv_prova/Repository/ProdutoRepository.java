package br.unipar.devbackend.atv_prova.Repository;

import br.unipar.devbackend.atv_prova.Model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
