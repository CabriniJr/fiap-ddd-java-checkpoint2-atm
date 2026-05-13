package br.com.fiapbank.model;

import java.util.Objects;

public class Cliente extends BaseEntity {

    private final String nomeCompleto;

    public Cliente(String nomeCompleto) {
        super();
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome completo eh obrigatorio.");
        }
        this.nomeCompleto = nomeCompleto.trim();
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public String obterPrimeiroNome() {
        Integer espaco = nomeCompleto.indexOf(' ');
        if (espaco < 0) return nomeCompleto;
        return nomeCompleto.substring(0, espaco);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        Cliente outro = (Cliente) obj;
        return Objects.equals(getId(), outro.getId())
                && Objects.equals(nomeCompleto, outro.nomeCompleto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), nomeCompleto);
    }
}
