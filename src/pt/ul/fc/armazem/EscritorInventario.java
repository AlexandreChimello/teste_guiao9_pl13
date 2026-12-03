package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorInventario {

    public static void agruparProduto() {
        System.out.println("A agrupar produto");
        calcularImposto();
    }

    public static void calcularImposto() {
        System.out.println("A calcular imposto");
        // Esta espera só acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 87 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
