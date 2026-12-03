package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorHistorico {

    public static void comporEntrega() {
        System.out.println("A compor entrega");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 44000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverCatalogo() {
        System.out.println("A rever catálogo");
    }
}
