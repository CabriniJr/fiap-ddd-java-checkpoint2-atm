package br.com.fiapbank.model;

import java.util.Objects;

// representa o cliente do banco; o nome eh obrigatorio e validado aqui
// para que nenhuma instancia de Cliente nasca invalida.
public class Cliente extends BaseEntity {

    private static final String REGEX_NOME = "[a-zA-ZÀ-ú ]+";

    private final String nomeCompleto;

    public Cliente(String nomeCompleto) {
        super();
        if (nomeCompleto == null || nomeCompleto.isBlank()) {
            throw new IllegalArgumentException("Nome completo eh obrigatorio.");
        }
        String tratado = nomeCompleto.trim();
        if (!tratado.matches(REGEX_NOME)) {
            throw new IllegalArgumentException("Nome deve conter somente letras e espacos.");
        }
        this.nomeCompleto = tratado;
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
