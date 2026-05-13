package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.ContaFactory;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.model.Cliente;
import br.com.fiapbank.model.Conta;
import br.com.fiapbank.model.ContaAcesso;
import br.com.fiapbank.model.Dinheiro;

import java.util.Optional;
import java.util.Scanner;

public class TelaInicial {

    private static final String SEPARADOR = "─".repeat(50);
    private static final String REGEX_NOME = "[a-zA-ZÀ-ú ]+";
    private static final String REGEX_SENHA =
            "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()\\-_+=?><]).{8,}$";

    private final ContaRepository repositorio;
    private final Scanner leitor;

    public TelaInicial(ContaRepository repositorio, Scanner leitor) {
        this.repositorio = repositorio;
        this.leitor = leitor;
    }

    public void iniciar() {
        System.out.println(Mensagens.LOGO.getTexto());
        Boolean rodando = Boolean.TRUE;
        while (Boolean.TRUE.equals(rodando)) {
            System.out.println(Mensagens.OP_INICIO.getTexto());
            System.out.print("-> ");
            String entrada = leitor.nextLine().trim();
            switch (entrada) {
                case "1" -> realizarLogin();
                case "2" -> realizarCadastro();
                case "0" -> rodando = Boolean.FALSE;
                default -> System.out.println("  ✘ Opcao invalida.");
            }
        }
        System.out.println("  Obrigado por usar o FIAP Bank ATM.");
    }

    private void realizarCadastro() {
        System.out.println(Mensagens.CADASTRO_NOME.getTexto());
        System.out.print("-> ");
        String nome = leitor.nextLine().trim();
        if (!validarNome(nome)) return;
        if (Boolean.TRUE.equals(repositorio.existePorNome(nome))) {
            System.out.println("  ✘ Ja existe uma conta para este cliente.");
            return;
        }

        System.out.println(Mensagens.CADASTRO_SENHA.getTexto());
        System.out.print("-> ");
        String senha = leitor.nextLine();
        if (!validarSenha(senha)) return;

        System.out.println(Mensagens.CADASTRO_TIPO_CONTA.getTexto());
        System.out.print("-> ");
        String tipo = leitor.nextLine().trim();

        try {
            Cliente cliente = new Cliente(nome);
            ContaAcesso acesso = new ContaAcesso(senha);
            Conta conta;
            ContaFactory fabrica = ContaFactory.getInstance();
            switch (tipo) {
                case "1" -> conta = fabrica.criarContaCorrente(cliente, acesso, Dinheiro.ZERO);
                case "2" -> conta = fabrica.criarContaPoupanca(cliente, acesso, Dinheiro.ZERO);
                default -> {
                    System.out.println("  ✘ Tipo de conta invalido.");
                    return;
                }
            }
            repositorio.salvar(conta);
            System.out.printf("  ✔ Conta criada para %s.%n", cliente.obterPrimeiroNome());
        } catch (RuntimeException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void realizarLogin() {
        System.out.println(Mensagens.LOGIN_NOME.getTexto());
        System.out.print("-> ");
        String nome = leitor.nextLine().trim();

        Optional<Conta> achada = repositorio.buscarPorNomeCliente(nome);
        if (achada.isEmpty()) {
            System.out.println("  ✘ Cliente nao encontrado.");
            return;
        }

        Conta conta = achada.get();
        AutorizacaoService autorizacao = new AutorizacaoService(conta);

        Boolean autenticou = Boolean.FALSE;
        while (Boolean.FALSE.equals(autorizacao.estaBloqueada())
                && Boolean.FALSE.equals(autenticou)) {
            System.out.println(SEPARADOR);
            System.out.println(Mensagens.LOGIN_SENHA.getTexto() + conta.getCliente().getNomeCompleto());
            System.out.print("-> ");
            String senha = leitor.nextLine();
            autenticou = autorizacao.autorizar(senha);
            if (Boolean.FALSE.equals(autenticou)
                    && Boolean.FALSE.equals(autorizacao.estaBloqueada())) {
                System.out.println("  ✘ Senha incorreta. Tentativas restantes: "
                        + autorizacao.tentativasRestantes());
            }
        }

        if (Boolean.TRUE.equals(autorizacao.estaBloqueada())) {
            System.out.println("  ✘ Conta bloqueada por excesso de tentativas.");
            return;
        }

        System.out.printf("  ✔ Bem-vindo, %s!%n", conta.getCliente().obterPrimeiroNome());
        ContaService contaService = new ContaService(conta);
        TerminalBancarioController controller =
                new TerminalBancarioController(contaService, autorizacao, leitor);
        controller.exibirMenuPrincipal();
    }

    private Boolean validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            System.out.println("  ✘ Nome invalido.");
            return Boolean.FALSE;
        }
        if (!nome.matches(REGEX_NOME)) {
            System.out.println("  ✘ Nome deve conter somente letras e espacos.");
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    private Boolean validarSenha(String senha) {
        if (senha == null || !senha.matches(REGEX_SENHA)) {
            System.out.println("  ✘ Senha nao atende aos requisitos.");
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}
