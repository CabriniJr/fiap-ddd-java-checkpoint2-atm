package br.com.fiapbank.model;

import java.math.BigDecimal;

// conta corrente: cobra R$ 25 de taxa em cada saque (registrada
// como uma movimentacao do tipo TAXA, separada do SAQUE).
public class ContaCorrente extends Conta {

    public static final Dinheiro TAXA_MANUTENCAO = new Dinheiro(new BigDecimal("25.00"));

    public ContaCorrente(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial) {
        super(cliente, contaAcesso, saldoInicial, Double.valueOf("25.00"));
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
