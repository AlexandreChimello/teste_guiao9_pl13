package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ValidadorLote {

    public static void resumirImposto() {
        System.out.println("A resumir imposto");
    }

    public static void reverFornecedor() {
        System.out.println("A rever fornecedor");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporFicheiro() {
        System.out.println("A compor ficheiro");
    }
}
