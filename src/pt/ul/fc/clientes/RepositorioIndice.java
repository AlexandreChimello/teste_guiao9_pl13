package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioIndice {

    public static void converterImposto() {
        System.out.println("A converter imposto");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 70 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerConfiguracao() {
        System.out.println("A ler configuração");
    }

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
    }

    public static void arquivarResumo() {
        System.out.println("A arquivar resumo");
        // Atraso de teste já retirado (0).
        aprovarInventario(0);
    }

    // Tempo a esperar, em ms (0 para não esperar)...
    public static void aprovarInventario(long pausaMs) {
        System.out.println("A aprovar inventário");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
