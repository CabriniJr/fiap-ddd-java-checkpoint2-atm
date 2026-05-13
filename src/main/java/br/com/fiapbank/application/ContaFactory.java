package br.com.fiapbank.application;

import br.com.fiapbank.model.Cliente;
import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;
import br.com.fiapbank.model.ContaCorrente;
import br.com.fiapbank.model.ContaPoupanca;
import br.com.fiapbank.model.Dinheiro;

// singleton: so existe uma fabrica de contas no sistema (inicializacao eager,
// segura em qualquer cenario de inicializacao da JVM).
public class ContaFactory {

    private static final ContaFactory INSTANCE = new ContaFactory();

    private ContaFactory() {
    }

    public static ContaFactory getInstance() {
        return INSTANCE;
    }

    public Conta criarContaCorrente(Cliente cliente, ContaAcesso acesso, Dinheiro saldoInicial) {
        return new ContaCorrente(cliente, acesso, saldoInicial);
    }

    public Conta criarContaPoupanca(Cliente cliente, ContaAcesso acesso, Dinheiro saldoInicial) {
        return new ContaPoupanca(cliente, acesso, saldoInicial);
    }
}
