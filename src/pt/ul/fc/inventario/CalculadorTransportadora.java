package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CalculadorTransportadora {

    public static void sincronizarInventario() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A sincronizar inventário");
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void indexarTabela(long esperaMs) {
        System.out.println("A indexar tabela");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void medirPermissao() {
        System.out.println("A medir permissão");
    }

    public static void processarFicheiro() {
        // Antes havia aqui um timeout; já foi removido!
        System.out.println("A processar ficheiro");
    }
}
