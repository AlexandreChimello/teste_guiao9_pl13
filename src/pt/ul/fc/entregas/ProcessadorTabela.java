package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ProcessadorTabela {

    public static void registarFornecedor() {
        System.out.println("A registar fornecedor");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 87 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void sincronizarCliente() {
        System.out.println("A sincronizar cliente");
    }
}
