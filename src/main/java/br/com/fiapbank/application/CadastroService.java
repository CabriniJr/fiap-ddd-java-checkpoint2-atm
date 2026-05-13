package br.com.fiapbank.application;

import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.model.Cliente;
import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;
import br.com.fiapbank.model.Dinheiro;

// orquestra o cadastro de novos clientes: monta Cliente + ContaAcesso,
// pede a fabrica para criar a Conta e persiste no repositorio.
// assim a tela so precisa repassar (nome, senha, tipo) sem conhecer model.
public class CadastroService {

    private final ContaRepository repositorio;

    public CadastroService(ContaRepository repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("Repositorio eh obrigatorio.");
        }
        this.repositorio = repositorio;
    }

    public Conta cadastrarContaCorrente(String nome, String senha) {
        Conta conta = ContaFactory.getInstance()
                .criarContaCorrente(montarCliente(nome), new ContaAcesso(senha), Dinheiro.ZERO);
        repositorio.salvar(conta);
        return conta;
    }

    public Conta cadastrarContaPoupanca(String nome, String senha) {
        Conta conta = ContaFactory.getInstance()
                .criarContaPoupanca(montarCliente(nome), new ContaAcesso(senha), Dinheiro.ZERO);
        repositorio.salvar(conta);
        return conta;
    }

    private Cliente montarCliente(String nome) {
        if (Boolean.TRUE.equals(repositorio.existePorNome(nome))) {
            throw new IllegalStateException("Ja existe conta para o cliente informado.");
        }
        return new Cliente(nome);
    }
}
