package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CalculadorPermissao {

    public static void normalizarSaldo() {
        System.out.println("A normalizar saldo");
    }

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
        agruparPedido();
    }

    public static void agruparPedido() {
        System.out.println("A agrupar pedido");
        ProcessadorPagamento.registarProduto();
        ProcessadorPagamento.exportarPedido();
    }
}
