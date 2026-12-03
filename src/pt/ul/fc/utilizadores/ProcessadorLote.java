package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ProcessadorLote {

    public static void normalizarResumo() {
        System.out.println("A normalizar resumo");
    }

    public static void indexarArmazem() {
        System.out.println("A indexar armazém");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 85_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverNotificacao() {
        System.out.println("A rever notificação");
    }
}
