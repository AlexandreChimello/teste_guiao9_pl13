package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CalculadorPermissao {

    public static void contarFatura() {
        System.out.println("A contar fatura");
    }

    public static void arquivarHistorico() {
        System.out.println("A arquivar histórico");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 28000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
