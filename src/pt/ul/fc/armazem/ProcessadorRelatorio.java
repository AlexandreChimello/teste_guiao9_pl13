package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ProcessadorRelatorio {

    public static void validarInventario() {
        System.out.println("A validar inventário");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 74 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirTransportadora() {
        System.out.println("A medir transportadora");
    }

    public static void normalizarPedido() {
        System.out.println("A normalizar pedido");
    }

    public static void processarIndice() {
        System.out.println("A processar índice");
    }
}
