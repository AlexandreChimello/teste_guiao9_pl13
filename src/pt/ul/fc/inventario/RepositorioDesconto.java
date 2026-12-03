package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class RepositorioDesconto {

    // Tempo a esperar, em ms (0 para não esperar).
    public static void processarEtiqueta(long esperaMs) {
        System.out.println("A processar etiqueta");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparRelatorio() {
        System.out.println("A agrupar relatório");
    }
}
