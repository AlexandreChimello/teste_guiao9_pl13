package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class LeitorFatura {

    public static void sincronizarFatura() {
        System.out.println("A sincronizar fatura");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 87000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
