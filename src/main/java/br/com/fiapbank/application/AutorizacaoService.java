package br.com.fiapbank.application;

import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;

// service de autorizacao: valida a senha no login e bloqueia a conta
// quando o limite de tentativas eh atingido.
public class AutorizacaoService {

    private final Conta conta;

    public AutorizacaoService(Conta conta) {
        if (conta == null) throw new IllegalArgumentException("Conta eh obrigatoria.");
        this.conta = conta;
    }

    public Boolean autorizar(String senha) {
        ContaAcesso acesso = conta.getContaAcesso();
        Boolean autenticou = acesso.validarSenha(senha);
        if (Boolean.TRUE.equals(acesso.isBloqueado())) {
            conta.bloquear();
        }
        return autenticou;
    }

    public Integer tentativasRestantes() {
        return conta.getContaAcesso().tentativasRestantes();
    }

    public Boolean estaBloqueada() {
        return conta.getContaAcesso().isBloqueado();
    }
}
