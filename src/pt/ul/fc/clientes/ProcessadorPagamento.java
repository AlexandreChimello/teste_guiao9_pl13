package pt.ul.fc.clientes;

import pt.ul.fc.relatorios.CalculadorCliente;

/** Funções do módulo clientes. */
public class ProcessadorPagamento {

    public static void registarProduto() {
        System.out.println("A registar produto");
        registarFornecedor();
    }

    public static void registarFornecedor() {
        System.out.println("A registar fornecedor");
    }

    public static void exportarPedido() {
        System.out.println("A exportar pedido");
        importarFatura();
        CalculadorCliente.filtrarEncomenda();
    }

    public static void importarFatura() {
        System.out.println("A importar fatura");
    }
}
