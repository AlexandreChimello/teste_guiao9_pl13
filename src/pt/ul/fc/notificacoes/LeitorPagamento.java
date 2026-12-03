package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorPagamento {

    public static void converterPerfil() {
        System.out.println("A converter perfil");
        // Esta espera so acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 50 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        associarEtiqueta();
    }

    public static void associarEtiqueta() {
        System.out.println("A associar etiqueta");
    }

    public static void associarStock() {
        System.out.println("A associar stock");
        verificarLote();
    }

    public static void verificarLote() {
        System.out.println("A verificar lote");
    }
}
