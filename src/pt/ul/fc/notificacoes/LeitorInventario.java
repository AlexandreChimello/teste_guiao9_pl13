package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorInventario {

    public static void atualizarRelatorio() {
        System.out.println("A atualizar relatório");
    }

    public static void atualizarTransportadora() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A atualizar transportadora");
        LeitorPagamento.converterPerfil();
    }
}
