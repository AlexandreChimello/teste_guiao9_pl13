package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorFatura2 {

    public static void sincronizarStock() {
        System.out.println("A sincronizar stock");
    }

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
    }

    public static void analisarArmazem() {
        System.out.println("A analisar armazém");
    }

    public static void indexarPermissao() {
        System.out.println("A indexar permissão");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 70 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
