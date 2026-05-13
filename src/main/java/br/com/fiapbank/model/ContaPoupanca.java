package br.com.fiapbank.model;

import java.math.BigDecimal;

// conta poupanca: nao cobra taxa em saque e rende 1% ao mes (RENDIMENTO).
public class ContaPoupanca extends Conta {

    public static final BigDecimal RENDIMENTO_MENSAL = new BigDecimal("1.0");

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, Double.valueOf("1.0"));
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        // Poupanca nao cobra taxa no saque.
    }

    public void aplicarTaxaMensal() {
        if (this.saldo.ehZero()) return;
        Dinheiro rendimento = this.saldo.percentual(RENDIMENTO_MENSAL);
        creditarSemRegistrar(rendimento);
        registrarMovimentacao(TipoMovimentacao.RENDIMENTO, rendimento);
    }
}
