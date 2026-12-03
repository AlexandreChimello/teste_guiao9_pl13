package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorPedido {

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void analisarProduto(long timeoutMs) {
        System.out.println("A analisar produto");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cancelarProduto() {
        System.out.println("A cancelar produto");
    }

    public static void registarStock() {
        System.out.println("A registar stock");
    }
}
