package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class LeitorPermissao {

    public static void associarPermissao() {
        System.out.println("A associar permissão");
    }

    public static void ordenarIndice() {
        System.out.println("A ordenar índice");
    }

    public static void cancelarRegisto() {
        System.out.println("A cancelar registo");
    }

    public static void processarArmazem() {
        // a versao lenta desta funcao ja nao existe.
        System.out.println("A processar armazém");
        // atraso de teste ja retirado (0).
        GestorProduto.converterCliente(0);
    }
}
