package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteNotificacao {

    public static void cancelarProduto() {
        // Modo de depuração já desligado aqui.
        System.out.println("A cancelar produto");
    }

    public static void ordenarFicheiro() {
        System.out.println("A ordenar ficheiro");
    }

    public static void converterMorada() {
        System.out.println("A converter morada");
    }

    public static void associarFatura() {
        System.out.println("A associar fatura");
    }

    public static void agruparStock() {
        System.out.println("A agrupar stock");
    }

    public static void analisarPagamento() {
        System.out.println("A analisar pagamento");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 79_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
