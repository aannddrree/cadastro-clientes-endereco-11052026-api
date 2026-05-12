package br.com.exemplo.clientes.service;

import br.com.exemplo.clientes.dto.EnderecoRequestDTO;
import br.com.exemplo.clientes.dto.ViaCepResponseDTO;
import br.com.exemplo.clientes.model.Endereco;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class EnderecoService {

    private final RestTemplate restTemplate;

    public EnderecoService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Endereco carregarEnderecoPorCep(EnderecoRequestDTO dto) {
        if (dto == null || dto.getCep() == null || dto.getNumero() == null) {
            throw new RuntimeException("CEP e número são obrigatórios.");
        }

        String cepLimpo = dto.getCep().replaceAll("\\D", "");

        if (cepLimpo.length() != 8) {
            throw new RuntimeException("CEP inválido. Digite um CEP com 8 números.");
        }

        String url = "https://viacep.com.br/ws/" + cepLimpo + "/json/";
        ViaCepResponseDTO resposta = restTemplate.getForObject(url, ViaCepResponseDTO.class);

        if (resposta == null || Boolean.TRUE.equals(resposta.getErro())) {
            throw new RuntimeException("Endereço não encontrado para o CEP informado.");
        }

        Endereco endereco = new Endereco();
        endereco.setCep(resposta.getCep());
        endereco.setLogradouro(resposta.getLogradouro());
        endereco.setCidade(resposta.getLocalidade());
        endereco.setBairro(resposta.getBairro());
        endereco.setNumero(dto.getNumero());

        return endereco;
    }
}
