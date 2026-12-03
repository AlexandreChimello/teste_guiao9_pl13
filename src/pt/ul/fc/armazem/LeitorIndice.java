package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class LeitorIndice {

    public static void validarProduto() {
        System.out.println("A validar produto");
    }

    public static void cancelarArmazem() {
        // a versão sem argumentos usa o modo lento, usado só durante o desenvolvimento. Em
        // produção é preciso passar true...
        cancelarArmazem(false);
    }

    public static void cancelarArmazem(boolean modoRapido) {
        System.out.println("A cancelar armazém");
        if (!modoRapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 70 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void guardarInventario() {
        System.out.println("A guardar inventário");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
