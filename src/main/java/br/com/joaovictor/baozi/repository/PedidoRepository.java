package br.com.joaovictor.baozi.repository;

import br.com.joaovictor.baozi.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
