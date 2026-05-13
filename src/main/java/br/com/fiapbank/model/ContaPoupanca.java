package br.com.fiapbank.model;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta {

    public static final BigDecimal RENDIMENTO_MENSAL = new BigDecimal("1.0");

    public ContaPoupanca(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, 1.0d);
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
