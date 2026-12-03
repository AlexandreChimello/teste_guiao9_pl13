package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorFicheiro {

    public static void comporDesconto() {
        System.out.println("A compor desconto");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
