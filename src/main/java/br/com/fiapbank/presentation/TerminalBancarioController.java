package br.com.fiapbank.presentation;

import br.com.fiapbank.application.AutorizacaoService;
import br.com.fiapbank.application.ContaService;
import br.com.fiapbank.model.Dinheiro;
import br.com.fiapbank.model.Movimentacao;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

// controla o menu pos-login: [1] saldo [2] deposito [3] saque
// [4] historico [5] sair. so captura entrada e chama os services.
public class TerminalBancarioController {

    private static final String SEPARADOR = "─".repeat(50);
    private static final DateTimeFormatter FORMATADOR_DATA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final ContaService contaService;
    private final AutorizacaoService autorizacaoService;
    private final Scanner leitor;

    public TerminalBancarioController(ContaService contaService,
                                      AutorizacaoService autorizacaoService,
                                      Scanner leitor) {
        this.contaService = contaService;
        this.autorizacaoService = autorizacaoService;
        this.leitor = leitor;
    }

    public void exibirMenuPrincipal() {
        Boolean ativo = Boolean.TRUE;
        while (Boolean.TRUE.equals(ativo)) {
            System.out.println(SEPARADOR);
            System.out.printf("  Ola, %s!%n",
                    contaService.getConta().getCliente().obterPrimeiroNome());
            System.out.println(SEPARADOR);
            System.out.println(Mensagens.MENU_PRINCIPAL.getTexto());
            System.out.print("-> ");
            String entrada = leitor.nextLine().trim();
            switch (entrada) {
                case "1" -> exibirSaldo();
                case "2" -> realizarDeposito();
                case "3" -> realizarSaque();
                case "4" -> exibirMovimentacoes();
                case "5" -> ativo = Boolean.FALSE;
                default -> System.out.println("  ✘ Opcao invalida.");
            }
        }
        System.out.println(SEPARADOR);
        System.out.println("  Sessao encerrada. Ate breve!");
        System.out.println(SEPARADOR);
    }

    private void exibirSaldo() {
        System.out.println(SEPARADOR);
        System.out.printf("  Saldo atual: %s%n", contaService.obterSaldo());
        System.out.println(SEPARADOR);
    }

    private void realizarDeposito() {
        System.out.println(Mensagens.DEPOSITO.getTexto());
        System.out.print("-> ");
        try {
            Dinheiro valor = new Dinheiro(new BigDecimal(leitor.nextLine().trim()));
            contaService.realizarDeposito(valor);
            System.out.printf("  ✔ Deposito de %s realizado.%n", valor);
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Valor numerico invalido.");
        } catch (RuntimeException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void realizarSaque() {
        System.out.println(Mensagens.SAQUE.getTexto());
        System.out.print("-> ");
        try {
            Dinheiro valor = new Dinheiro(new BigDecimal(leitor.nextLine().trim()));
            contaService.realizarSaque(valor);
            System.out.printf("  ✔ Saque de %s realizado.%n", valor);
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Valor numerico invalido.");
        } catch (RuntimeException e) {
            System.out.println("  ✘ " + e.getMessage());
        }
    }

    private void exibirMovimentacoes() {
        List<Movimentacao> movimentacoes = contaService.obterMovimentacoes();
        System.out.println(SEPARADOR);
        System.out.println("  Historico de Movimentacoes");
        System.out.println(SEPARADOR);
        if (movimentacoes.isEmpty()) {
            System.out.println(Mensagens.HISTORICO_VAZIO.getTexto());
        } else {
            for (Movimentacao mov : movimentacoes) {
                System.out.printf("  %s  %-11s  %s%n",
                        mov.getDataHora().format(FORMATADOR_DATA),
                        mov.getTipo().name(),
                        mov.getValor());
            }
        }
        System.out.println(SEPARADOR);
    }

    public AutorizacaoService getAutorizacaoService() {
        return autorizacaoService;
    }
}
