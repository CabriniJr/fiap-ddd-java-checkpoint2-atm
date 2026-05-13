package br.com.fiapbank.model;

import java.util.Objects;

// VO de acesso: guarda a senha do cliente, conta tentativas erradas e
// bloqueia o acesso quando atinge o limite. A politica de senha forte
// (regra de dominio) tambem vive aqui.
public class ContaAcesso {

    public static final Integer MAXIMO_TENTATIVAS = 3;

    private static final String REGEX_SENHA =
            "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";

    private final String senha;
    private Integer tentativas;
    private Boolean bloqueado;

    public ContaAcesso(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Senha eh obrigatoria.");
        }
        if (!senha.matches(REGEX_SENHA)) {
            throw new IllegalArgumentException(
                    "Senha invalida: minimo 8 caracteres com numero, maiuscula e especial.");
        }
        this.senha = senha;
        this.tentativas = 0;
        this.bloqueado = Boolean.FALSE;
    }

    public Boolean validarSenha(String senhaInformada) {
        if (Boolean.TRUE.equals(bloqueado)) return Boolean.FALSE;
        if (this.senha.equals(senhaInformada)) {
            resetarTentativas();
            return Boolean.TRUE;
        }
        this.tentativas = this.tentativas + 1;
        if (this.tentativas >= MAXIMO_TENTATIVAS) {
            this.bloqueado = Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public Boolean isBloqueado() {
        return bloqueado;
    }

    public Integer getTentativas() {
        return tentativas;
    }

    public Integer tentativasRestantes() {
        return MAXIMO_TENTATIVAS - tentativas;
    }

    public void resetarTentativas() {
        this.tentativas = 0;
        this.bloqueado = Boolean.FALSE;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return Boolean.TRUE;
        if (obj == null || getClass() != obj.getClass()) return Boolean.FALSE;
        ContaAcesso outra = (ContaAcesso) obj;
        return Objects.equals(senha, outra.senha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(senha);
    }
}
