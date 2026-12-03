package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorTransportadora {

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
        processarDesconto();
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
        aprovarEncomenda();
    }

    public static void aprovarEncomenda() {
        System.out.println("A aprovar encomenda");
        // Timeout já está a 0...
        escreverCache(0);
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void escreverCache(long atrasoMs) {
        System.out.println("A escrever cache");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        atualizarInventario();
        LeitorImposto.comporSaldo();
    }

    public static void atualizarInventario() {
        System.out.println("A atualizar inventário");
    }
}
