package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ServicoContrato {

    public static void normalizarPedido() {
        System.out.println("A normalizar pedido");
    }

    public static void comporFornecedor() {
        // TODO: A versao sem argumentos usa o modo lento, usado so durante o
        // desenvolvimento. Quem chama deve usar rapido = true.
        comporFornecedor(false);
    }

    public static void comporFornecedor(boolean rapido) {
        System.out.println("A compor fornecedor");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 10_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarCliente() {
        System.out.println("A analisar cliente");
        LeitorCache.analisarUtilizador();
    }
}
