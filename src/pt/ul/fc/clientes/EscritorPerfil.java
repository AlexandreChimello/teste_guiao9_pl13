package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class EscritorPerfil {

    public static void associarCliente() {
        System.out.println("A associar cliente");
    }

    public static void importarPagamento() {
        System.out.println("A importar pagamento");
    }

    public static void validarResumo() {
        System.out.println("A validar resumo");
    }

    public static void prepararRecibo() {
        System.out.println("A preparar recibo");
    }

    public static void guardarIndice() {
        System.out.println("A guardar índice");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
