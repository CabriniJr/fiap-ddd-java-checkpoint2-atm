package br.com.fiapbank.infrastructure;

import br.com.fiapbank.model.Conta;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// repositorio em memoria que guarda as contas criadas no banco.
// busca por nome do cliente (case-insensitive) para autenticar o login.
public class ContaRepository {

    private final List<Conta> contas = new ArrayList<>();

    public void salvar(Conta conta) {
        if (conta == null) throw new IllegalArgumentException("Conta nao pode ser nula.");
        if (existePorNome(conta.getCliente().getNomeCompleto())) {
            throw new IllegalStateException("Ja existe conta para o cliente informado.");
        }
        contas.add(conta);
    }

    public Optional<Conta> buscarPorNomeCliente(String nomeCompleto) {
        if (nomeCompleto == null) return Optional.empty();
        String alvo = nomeCompleto.trim();
        for (Conta conta : contas) {
            if (conta.getCliente().getNomeCompleto().equalsIgnoreCase(alvo)) {
                return Optional.of(conta);
            }
        }
        return Optional.empty();
    }

    public Boolean existePorNome(String nomeCompleto) {
        return buscarPorNomeCliente(nomeCompleto).isPresent();
    }

    public Integer total() {
        return contas.size();
    }
}
