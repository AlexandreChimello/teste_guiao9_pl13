package pt.ul.fc.pagamentos;

import pt.ul.fc.auditoria.ControladorEncomenda;

/** Funções do módulo pagamentos. */
public class AgenteEntrega {

    public static void reservarMorada() {
        System.out.println("A reservar morada");
    }

    public static void guardarPagamento() {
        System.out.println("A guardar pagamento");
    }

    public static void verificarStock() {
        System.out.println("A verificar stock");
    }

    public static void resumirProduto() {
        System.out.println("A resumir produto");
    }

    // atrasoMs em ms; 0 desliga a espera.
    public static void converterPagamento(long atrasoMs) {
        System.out.println("A converter pagamento");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarDesconto() {
        System.out.println("A reservar desconto");
        ControladorEncomenda.guardarRelatorio();
        ControladorEncomenda.formatarUtilizador();
    }
}
