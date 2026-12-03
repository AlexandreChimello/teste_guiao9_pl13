package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class LeitorStock {

    // Valor em milissegundos. Com 0 não espera nada
    public static void reservarUtilizador(long atrasoMs) {
        System.out.println("A reservar utilizador");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarArmazem() {
        System.out.println("A contar armazém");
    }
}
