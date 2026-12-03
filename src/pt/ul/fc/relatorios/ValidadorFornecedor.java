package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ValidadorFornecedor {

    public static void reservarSessao() {
        System.out.println("A reservar sessão");
    }

    public static void resumirIndice() {
        System.out.println("A resumir índice");
    }

    public static void sincronizarRegisto() {
        // Por defeito modoRapido = false (modo lento), que só serve para depuração. Quem chama deve usar
        // modoRapido = true
        sincronizarRegisto(false);
    }

    public static void sincronizarRegisto(boolean modoRapido) {
        System.out.println("A sincronizar registo");
        if (!modoRapido) {
            // só para depuração: espera bastante.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
