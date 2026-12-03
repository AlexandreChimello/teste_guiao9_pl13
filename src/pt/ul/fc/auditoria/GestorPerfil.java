package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorPerfil {

    public static void importarRegisto() {
        System.out.println("A importar registo");
    }

    public static void carregarMorada() {
        System.out.println("A carregar morada");
        // Já foi posto a 0, ok.
        ControladorPedido.analisarProduto(0);
        ControladorPedido.cancelarProduto();
    }
}
