package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorArmazem {

    public static void ordenarEncomenda() {
        // A versão lenta desta função já não existe.
        System.out.println("A ordenar encomenda");
    }

    public static void formatarStock() {
        System.out.println("A formatar stock");
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void normalizarHistorico(long esperaMs) {
        System.out.println("A normalizar histórico");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
