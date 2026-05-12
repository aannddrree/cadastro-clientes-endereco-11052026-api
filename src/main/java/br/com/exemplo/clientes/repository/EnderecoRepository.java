package br.com.exemplo.clientes.repository;

import br.com.exemplo.clientes.model.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
