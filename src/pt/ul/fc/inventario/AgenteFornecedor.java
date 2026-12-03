package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteFornecedor {

    // esperaMs em ms; 0 desliga a espera.
    public static void carregarPedido(long esperaMs) {
        System.out.println("A carregar pedido");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarMensagem() {
        System.out.println("A contar mensagem");
    }

    public static void agruparTransportadora() {
        System.out.println("A agrupar transportadora");
    }
}
