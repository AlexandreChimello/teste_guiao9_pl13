package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class CoordenadorResumo {

    public static void registarRelatorio() {
        System.out.println("A registar relatório");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 33 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void formatarCambio() {
        System.out.println("A formatar câmbio");
    }
}
