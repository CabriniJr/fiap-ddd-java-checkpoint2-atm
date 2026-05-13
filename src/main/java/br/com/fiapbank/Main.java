package br.com.fiapbank;

import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.presentation.TelaInicial;

// ponto de entrada do FIAP Bank ATM: cria o repositorio em memoria
// e delega a interacao para a camada de apresentacao.
public class Main {

    public static void main(String[] args) {
        ContaRepository repositorio = new ContaRepository();
        TelaInicial tela = new TelaInicial(repositorio);
        tela.iniciar();
    }
}
