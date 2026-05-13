package br.com.fiapbank.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

// classe base das contas. protege o saldo, mantem o historico de
// movimentacoes e define o algoritmo do saque via Template Method
// (cada subclasse aplica a sua propria regra de taxa).
public abstract class Conta extends BaseEntity {

    protected final Cliente cliente;
    protected Dinheiro saldo;
    protected final Double taxa;
    protected StatusConta status;
    protected final LocalDate dataAbertura;
    protected final ContaAcesso contaAcesso;
    protected final List<Movimentacao> movimentacoes;

    protected Conta(Cliente cliente, ContaAcesso contaAcesso, Dinheiro saldoInicial, Double taxa) {
        super();
        if (cliente == null) throw new IllegalArgumentException("Cliente eh obrigatorio.");
        if (contaAcesso == null) throw new IllegalArgumentException("Acesso eh obrigatorio.");
        if (saldoInicial == null) throw new IllegalArgumentException("Saldo inicial eh obrigatorio.");
        if (taxa == null) throw new IllegalArgumentException("Taxa eh obrigatoria.");
        this.cliente = cliente;
        this.contaAcesso = contaAcesso;
        this.saldo = saldoInicial;
        this.taxa = taxa;
        this.status = StatusConta.ATIVA;
        this.dataAbertura = LocalDate.now();
        this.movimentacoes = new ArrayList<>();
    }

    public final void realizarDeposito(Dinheiro valor) {
        garantirAtiva();
        depositar(valor);
    }

    // Template Method do saque:
    //   1) verificar saldo
    //   2) debitar e registrar a movimentacao do tipo SAQUE
    //   3) aplicar a taxa especifica de cada tipo de conta
    public final void realizarSaque(Dinheiro valor) {
        garantirAtiva();
        if (valor == null || valor.ehZero()) {
            throw new IllegalArgumentException("Valor de saque invalido.");
        }
        if (valor.maiorQue(this.saldo)) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        sacar(valor);
        aplicarRegraDeTaxa();
    }

    protected abstract void aplicarRegraDeTaxa();

    private void depositar(Dinheiro valor) {
        if (valor == null || valor.ehZero()) {
            throw new IllegalArgumentException("Valor de deposito invalido.");
        }
        this.saldo = this.saldo.somar(valor);
        registrarMovimentacao(TipoMovimentacao.DEPOSITO, valor);
    }

    private void sacar(Dinheiro valor) {
        this.saldo = this.saldo.subtrair(valor);
        registrarMovimentacao(TipoMovimentacao.SAQUE, valor);
    }

    protected void registrarMovimentacao(TipoMovimentacao tipo, Dinheiro valor) {
        this.movimentacoes.add(new Movimentacao(LocalDateTime.now(), valor, tipo));
    }

    protected void debitarSemRegistrar(Dinheiro valor) {
        this.saldo = this.saldo.subtrair(valor);
    }

    protected void creditarSemRegistrar(Dinheiro valor) {
        this.saldo = this.saldo.somar(valor);
    }

    private void garantirAtiva() {
        if (this.status != StatusConta.ATIVA) {
            throw new IllegalStateException("Conta nao esta ativa.");
        }
    }

    public void bloquear() {
        this.status = StatusConta.BLOQUEADA;
    }

    public Dinheiro getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public StatusConta getStatus() {
        return status;
    }

    public ContaAcesso getContaAcesso() {
        return contaAcesso;
    }

    public Double getTaxa() {
        return taxa;
    }

    public List<Movimentacao> getMovimentacoes() {
        return Collections.unmodifiableList(movimentacoes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        Conta outra = (Conta) obj;
        return Objects.equals(getId(), outra.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}
