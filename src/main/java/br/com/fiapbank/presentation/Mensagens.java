package br.com.fiapbank.presentation;

// textos e logo usados pelas telas do terminal, centralizados aqui
// para facilitar manutencao (mesmo padrao usado no CP1).
public enum Mensagens {

    LOGO("""
                      _____                _____                    _____         \s
                     /\\    \\              /\\    \\                  /\\    \\        \s
                    /::\\    \\            /::\\    \\                /::\\____\\       \s
                   /::::\\    \\           \\:::\\    \\              /::::|   |       \s
                  /::::::\\    \\           \\:::\\    \\            /:::::|   |       \s
                 /:::/\\:::\\    \\           \\:::\\    \\          /::::::|   |       \s
                /:::/__\\:::\\    \\           \\:::\\    \\        /:::/|::|   |       \s
               /::::\\   \\:::\\    \\          /::::\\    \\      /:::/ |::|   |       \s
              /::::::\\   \\:::\\    \\        /::::::\\    \\    /:::/  |::|___|______ \s
             /:::/\\:::\\   \\:::\\    \\      /:::/\\:::\\    \\  /:::/   |::::::::\\    \\\s
            /:::/  \\:::\\   \\:::\\____\\    /:::/  \\:::\\____\\/:::/    |:::::::::\\____\\
            \\::/    \\:::\\  /:::/    /   /:::/    \\::/    /\\::/    / ~~~~~/:::/    /
             \\/____/ \\:::\\/:::/    /   /:::/    / \\/____/  \\/____/      /:::/    /\s
                      \\::::::/    /   /:::/    /                       /:::/    / \s
                       \\::::/    /   /:::/    /                       /:::/    /  \s
                       /:::/    /    \\::/    /                       /:::/    /   \s
                      /:::/    /      \\/____/                       /:::/    /    \s
                     /:::/    /                                    /:::/    /     \s
                    /:::/    /                                    /:::/    /      \s
                    \\::/    /                                     \\::/    /       \s
                     \\/____/                                       \\/____/        \s
            """),
    OP_INICIO("""
            [ 1 ] Login
            [ 2 ] Cadastro
            [ 0 ] Sair
            """),
    MENU_PRINCIPAL("""
            [ 1 ] Consultar Saldo
            [ 2 ] Fazer Deposito
            [ 3 ] Fazer Saque
            [ 4 ] Historico de Movimentacoes
            [ 5 ] Sair
            """),
    CADASTRO_NOME("""
            CADASTRO --> Digite seu nome completo:
            """),
    CADASTRO_SENHA("""
            Digite sua senha:
              - Minimo 8 caracteres
              - Ao menos um numero
              - Ao menos uma letra maiuscula
              - Ao menos um caractere especial: !@#$%^&*()-_+=?>
            """),
    CADASTRO_TIPO_CONTA("""
            Escolha o tipo de conta:
            [ 1 ] Conta Corrente (taxa de R$ 25,00 por saque)
            [ 2 ] Conta Poupanca
            """),
    LOGIN_NOME("""
            LOGIN --> Digite seu nome completo:
            """),
    LOGIN_SENHA("Senha para: "),
    DEPOSITO("""
            Deposito --> Digite o valor:
            """),
    SAQUE("""
            Saque --> Digite o valor:
            """),
    HISTORICO_VAZIO("""
              (sem movimentacoes registradas)
            """);

    private final String texto;

    Mensagens(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }
}
