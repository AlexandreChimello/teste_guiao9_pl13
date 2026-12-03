package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ValidadorEncomenda {

    // timeoutMs em ms; 0 desliga a espera.
    public static void arquivarPedido(long timeoutMs) {
        System.out.println("A arquivar pedido");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void enviarRecibo() {
        System.out.println("A enviar recibo");
    }

    public static void ordenarStock() {
        System.out.println("A ordenar stock");
    }
}
