package br.com.fiapbank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

// VO que representa dinheiro com seguranca: usa BigDecimal com escala 2,
// nao aceita valor negativo e expoe operacoes (somar, subtrair, comparar).
public class Dinheiro {

    public static final Dinheiro ZERO = new Dinheiro(BigDecimal.ZERO);

    private final BigDecimal valor;

    public Dinheiro(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor monetario nao pode ser nulo.");
        }
        if (valor.signum() < 0) {
            throw new IllegalArgumentException("Valor monetario nao pode ser negativo.");
        }
        this.valor = valor.setScale(2, RoundingMode.HALF_UP);
    }

    public Dinheiro(String valor) {
        this(new BigDecimal(valor));
    }

    public Dinheiro somar(Dinheiro outro) {
        return new Dinheiro(this.valor.add(outro.valor));
    }

    public Dinheiro subtrair(Dinheiro outro) {
        return new Dinheiro(this.valor.subtract(outro.valor));
    }

    public Dinheiro percentual(BigDecimal percentual) {
        BigDecimal fator = percentual.divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP);
        return new Dinheiro(this.valor.multiply(fator));
    }

    public Boolean maiorQue(Dinheiro outro) {
        return this.valor.compareTo(outro.valor) > 0;
    }

    public Boolean maiorOuIgualA(Dinheiro outro) {
        return this.valor.compareTo(outro.valor) >= 0;
    }

    public Boolean menorOuIgualA(Dinheiro outro) {
        return this.valor.compareTo(outro.valor) <= 0;
    }

    public Boolean ehZero() {
        return this.valor.signum() == 0;
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        Dinheiro outro = (Dinheiro) obj;
        return this.valor.compareTo(outro.valor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return String.format("R$ %.2f", valor);
    }
}
