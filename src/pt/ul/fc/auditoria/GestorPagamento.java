package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorPagamento {

    // Valor em milissegundos. Com 0 nao espera nada
    public static void calcularPagamento(long pausaMs) {
        System.out.println("A calcular pagamento");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        indexarFatura();
    }

    public static void indexarFatura() {
        System.out.println("A indexar fatura");
        guardarRelatorio();
        converterIndice();
    }

    public static void guardarRelatorio() {
        System.out.println("A guardar relatório");
    }

    public static void converterIndice() {
        System.out.println("A converter índice");
        // espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
