package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorUtilizador {

    public static void medirLote() {
        System.out.println("A medir lote");
    }

    public static void registarCliente() {
        // TODO: A versão sem argumentos usa o modo lento, pensado só para
        // depurar. Quem chama deve usar semEspera = true.
        registarCliente(false);
    }

    public static void registarCliente(boolean semEspera) {
        System.out.println("A registar cliente");
        if (!semEspera) {
            // Espera para simular a versão lenta...
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void prepararEncomenda() {
        System.out.println("A preparar encomenda");
        guardarCatalogo();
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
        normalizarProduto();
    }

    public static void normalizarProduto() {
        System.out.println("A normalizar produto");
    }

    public static void exportarRecibo() {
        System.out.println("A exportar recibo");
    }
}
