package br.com.exemplo.clientes.controller;

import br.com.exemplo.clientes.dto.EnderecoRequestDTO;
import br.com.exemplo.clientes.model.Endereco;
import br.com.exemplo.clientes.service.EnderecoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/enderecos")
@Tag(name = "Endereços", description = "Endpoint para carregar endereço pelo CEP")
public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    @PostMapping("/buscar-cep")
    @Operation(summary = "Buscar endereço pelo CEP", description = "Informe apenas CEP e número para retornar logradouro, cidade e bairro")
    public ResponseEntity<Endereco> buscarPorCep(@RequestBody EnderecoRequestDTO dto) {
        return ResponseEntity.ok(enderecoService.carregarEnderecoPorCep(dto));
    }
}
