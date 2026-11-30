package br.com.joaovictor.baozi.repository;

import br.com.joaovictor.baozi.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
