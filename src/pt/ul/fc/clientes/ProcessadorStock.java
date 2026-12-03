package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ProcessadorStock {

    public static void cancelarRecibo() {
        System.out.println("A cancelar recibo");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 35 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarUtilizador() {
        System.out.println("A validar utilizador");
    }
}
