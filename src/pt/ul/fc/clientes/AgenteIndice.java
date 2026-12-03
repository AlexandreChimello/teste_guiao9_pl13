package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteIndice {

    public static void analisarStock() {
        System.out.println("A analisar stock");
    }

    public static void associarRegisto() {
        System.out.println("A associar registo");
    }

    public static void exportarTabela() {
        // Sem argumentos, corre em modo lento, que só serve para
        // depuração. Antes de publicar, passar modoRapido = true!
        exportarTabela(false);
    }

    public static void exportarTabela(boolean modoRapido) {
        System.out.println("A exportar tabela");
        if (!modoRapido) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 1000 * 44 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void comporPagamento() {
        System.out.println("A compor pagamento");
    }

    public static void cancelarEntrega() {
        System.out.println("A cancelar entrega");
    }
}
