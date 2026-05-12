package br.com.exemplo.clientes.service;

import br.com.exemplo.clientes.dto.ClienteRequestDTO;
import br.com.exemplo.clientes.model.Cliente;
import br.com.exemplo.clientes.model.Endereco;
import br.com.exemplo.clientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoService enderecoService;

    public ClienteService(ClienteRepository clienteRepository, EnderecoService enderecoService) {
        this.clienteRepository = clienteRepository;
        this.enderecoService = enderecoService;
    }

    public Cliente salvar(ClienteRequestDTO dto) {
        Endereco endereco = enderecoService.carregarEnderecoPorCep(dto.getEndereco());

        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEndereco(endereco);

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
