package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorEntrega {

    public static void indexarProduto() {
        System.out.println("A indexar produto");
        reverIndice();
    }

    public static void reverIndice() {
        System.out.println("A rever índice");
        MotorSessao.indexarEntrega();
    }
}
