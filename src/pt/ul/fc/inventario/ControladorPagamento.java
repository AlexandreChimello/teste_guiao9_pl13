package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorPagamento {

    public static void analisarResumo() {
        System.out.println("A analisar resumo");
    }

    public static void importarContrato() {
        System.out.println("A importar contrato");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 57 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void formatarIndice() {
        System.out.println("A formatar índice");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 31_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
