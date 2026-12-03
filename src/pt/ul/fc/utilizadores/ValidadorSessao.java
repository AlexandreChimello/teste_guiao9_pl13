package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorSessao {

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
        // Só espera em modo de depuração (desligado)!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 45 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarIndice() {
        System.out.println("A processar índice");
    }
}
