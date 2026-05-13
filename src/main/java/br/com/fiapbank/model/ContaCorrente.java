package br.com.fiapbank.model;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {

    public static final Dinheiro TAXA_MANUTENCAO = new Dinheiro(new BigDecimal("25.00"));

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, 25.0d);
    }

    @Override
    protected void aplicarRegraDeTaxa() {
        if (TAXA_MANUTENCAO.maiorQue(this.saldo)) {
            return;
        }
        debitarSemRegistrar(TAXA_MANUTENCAO);
        registrarMovimentacao(TipoMovimentacao.TAXA, TAXA_MANUTENCAO);
    }
}
