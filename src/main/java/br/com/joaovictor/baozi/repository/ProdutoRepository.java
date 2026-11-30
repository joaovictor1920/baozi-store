package br.com.joaovictor.baozi.repository;

import br.com.joaovictor.baozi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
