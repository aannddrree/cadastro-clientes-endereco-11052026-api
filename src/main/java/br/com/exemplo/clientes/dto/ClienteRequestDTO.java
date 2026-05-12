package br.com.exemplo.clientes.dto;

public class ClienteRequestDTO {
    private String nome;
    private String telefone;
    private EnderecoRequestDTO endereco;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public EnderecoRequestDTO getEndereco() { return endereco; }
    public void setEndereco(EnderecoRequestDTO endereco) { this.endereco = endereco; }
}
