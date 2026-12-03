package pt.ul.fc.faturacao;

import pt.ul.fc.relatorios.CoordenadorPedido;

/** Funções do módulo faturacao. */
public class ServicoFicheiro {

    public static void limparInventario() {
        System.out.println("A limpar inventário");
    }

    public static void medirDesconto() {
        System.out.println("A medir desconto");
        reservarEntrega();
        aprovarRelatorio();
        reverCambio();
        CoordenadorPedido.cancelarMensagem();
    }

    public static void reservarEntrega() {
        System.out.println("A reservar entrega");
    }

    public static void aprovarRelatorio() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A aprovar relatório");
    }

    public static void reverCambio() {
        System.out.println("A rever câmbio");
    }
}
