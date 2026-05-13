package br.com.fiapbank.model;

import java.time.LocalDateTime;
import java.util.Objects;

// VO de uma operacao registrada no historico da conta:
// guarda quando aconteceu, o tipo (DEPOSITO/SAQUE/TAXA/RENDIMENTO) e o valor.
public class Movimentacao {

    private final LocalDateTime dataHora;
    private final Dinheiro valor;
    private final TipoMovimentacao tipo;

    public Movimentacao(LocalDateTime dataHora, Dinheiro valor, TipoMovimentacao tipo) {
        if (dataHora == null) throw new IllegalArgumentException("Data e hora sao obrigatorias.");
        if (valor == null) throw new IllegalArgumentException("Valor eh obrigatorio.");
        if (tipo == null) throw new IllegalArgumentException("Tipo de movimentacao eh obrigatorio.");
        this.dataHora = dataHora;
        this.valor = valor;
        this.tipo = tipo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public Dinheiro getValor() {
        return valor;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        Movimentacao outra = (Movimentacao) obj;
        return Objects.equals(dataHora, outra.dataHora)
                && Objects.equals(valor, outra.valor)
                && tipo == outra.tipo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataHora, valor, tipo);
    }
}
