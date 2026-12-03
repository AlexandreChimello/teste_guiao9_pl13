package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ServicoContrato {

    public static void exportarCatalogo() {
        System.out.println("A exportar catálogo");
    }

    public static void exportarFicheiro() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A exportar ficheiro");
        medirArmazem();
    }

    public static void medirArmazem() {
        System.out.println("A medir armazém");
        sincronizarCupao();
    }

    public static void sincronizarCupao() {
        System.out.println("A sincronizar cupão");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
    }
}
