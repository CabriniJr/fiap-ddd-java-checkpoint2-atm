package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.CadastroService;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.infrastructure.ContaRepository;
import br.com.fiapbank.model.Conta;

import java.util.Optional;
import java.util.Scanner;

// tela de login/cadastro/sair. apenas captura o que o usuario digita
// e repassa para a camada de aplicacao; nenhuma regra financeira aqui.
public class TelaInicial {

    private static final String SEPARADOR = "─".repeat(50);

    private final ContaRepository repositorio;
    private final CadastroService cadastroService;
    private final Scanner leitor;

    public TelaInicial(ContaRepository repositorio) {
        this.repositorio = repositorio;
        this.cadastroService = new CadastroService(repositorio);
        this.leitor = new Scanner(System.in);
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

        System.out.println(Mensagens.CADASTRO_SENHA.getTexto());
        System.out.print("-> ");
        String senha = leitor.nextLine();

        System.out.println(Mensagens.CADASTRO_TIPO_CONTA.getTexto());
        System.out.print("-> ");
        String tipo = leitor.nextLine().trim();

        // validações de nome/senha vêm do model (Cliente e ContaAcesso);
        // aqui só capturamos a exception e mostramos a mensagem.
        try {
            switch (tipo) {
                case "1" -> {
                    cadastroService.cadastrarContaCorrente(nome, senha);
                    System.out.println("  ✔ Conta Corrente criada com sucesso.");
                }
                case "2" -> {
                    cadastroService.cadastrarContaPoupanca(nome, senha);
                    System.out.println("  ✔ Conta Poupanca criada com sucesso.");
                }
                default -> System.out.println("  ✘ Tipo de conta invalido.");
            }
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
}
