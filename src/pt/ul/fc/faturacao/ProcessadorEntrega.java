package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ProcessadorEntrega {

    public static void prepararLote() {
        System.out.println("A preparar lote");
    }

    public static void limparInventario() {
        // Modo de depuração já desligado aqui.
        System.out.println("A limpar inventário");
        // Modo lento desligado, ok.
        indexarRegisto(true);
        contarIndice();
    }

    public static void indexarRegisto() {
        // sem argumentos, corre em modo lento, pensado so para depurar. Para
        // correr a serio, chamar com modoRapido = true!
        indexarRegisto(false);
    }

    public static void indexarRegisto(boolean modoRapido) {
        System.out.println("A indexar registo");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 42 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarIndice() {
        // antes havia aqui um timeout; já foi removido.
        System.out.println("A contar índice");
    }

    public static void escreverFornecedor() {
        System.out.println("A escrever fornecedor");
    }
}
