package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class LeitorFornecedor {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void reservarEncomenda(long timeoutMs) {
        System.out.println("A reservar encomenda");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularConfiguracao() {
        System.out.println("A calcular configuração");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 27_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverResumo() {
        System.out.println("A rever resumo");
    }

    public static void arquivarRelatorio() {
        System.out.println("A arquivar relatório");
    }
}
