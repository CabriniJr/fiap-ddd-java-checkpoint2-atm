package br.com.fiapbank;

import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.presentation.TelaInicial;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ContaRepository repositorio = new ContaRepository();
        try (Scanner leitor = new Scanner(System.in)) {
            TelaInicial tela = new TelaInicial(repositorio, leitor);
            tela.iniciar();
        }
    }
}
