package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class AgenteFornecedor {

    public static void carregarEncomenda() {
        System.out.println("A carregar encomenda");
    }

    public static void registarFornecedor() {
        System.out.println("A registar fornecedor");
    }

    public static void prepararConfiguracao() {
        System.out.println("A preparar configuração");
        GestorDesconto.guardarIndice();
    }
}
