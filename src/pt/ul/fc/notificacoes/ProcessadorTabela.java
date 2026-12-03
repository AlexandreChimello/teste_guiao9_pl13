package pt.ul.fc.notificacoes;

import pt.ul.fc.utilizadores.GestorCambio;

/** Funções do módulo notificacoes. */
public class ProcessadorTabela {

    public static void ordenarFicheiro() {
        System.out.println("A ordenar ficheiro");
    }

    public static void carregarNotificacao() {
        System.out.println("A carregar notificação");
    }

    public static void atualizarNotificacao() {
        System.out.println("A atualizar notificação");
        GestorCambio.analisarSaldo();
    }
}
