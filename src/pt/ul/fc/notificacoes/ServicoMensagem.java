package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ServicoMensagem {

    public static void registarPerfil() {
        // antes havia aqui um timeout; já foi removido.
        System.out.println("A registar perfil");
        comporFornecedor();
    }

    public static void comporFornecedor() {
        // Modo de depuração já desligado aqui.
        System.out.println("A compor fornecedor");
    }
}
