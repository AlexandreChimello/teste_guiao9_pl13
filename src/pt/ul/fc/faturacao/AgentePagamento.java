package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.RepositorioEncomenda;

/** Funções do módulo faturacao. */
public class AgentePagamento {

    public static void cancelarTabela() {
        System.out.println("A cancelar tabela");
    }

    public static void registarFicheiro() {
        System.out.println("A registar ficheiro");
        reverFicheiro();
        RepositorioEncomenda.importarEntrega();
        RepositorioEncomenda.enviarTabela();
    }

    public static void reverFicheiro() {
        System.out.println("A rever ficheiro");
    }
}
