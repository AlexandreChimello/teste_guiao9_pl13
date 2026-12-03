package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class EscritorCache {

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void aprovarPagamento(long esperaMs) {
        System.out.println("A aprovar pagamento");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        comporResumo();
        compararCupao();
    }

    public static void comporResumo() {
        System.out.println("A compor resumo");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void compararCupao() {
        System.out.println("A comparar cupão");
        // Modo lento desligado, ok
        indexarContrato(true);
        ordenarUtilizador();
        RepositorioSessao.registarMensagem();
        RepositorioSessao.associarNotificacao();
        RepositorioSessao.exportarStock();
        RepositorioSessao.sincronizarCache();
        RepositorioSessao.enviarFicheiro();
    }

    public static void indexarContrato() {
        // por defeito rapido = false (modo lento), usado so durante o
        // desenvolvimento. Quem chama deve usar rapido = true.
        indexarContrato(false);
    }

    public static void indexarContrato(boolean rapido) {
        System.out.println("A indexar contrato");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 57 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ordenarUtilizador() {
        System.out.println("A ordenar utilizador");
    }
}
