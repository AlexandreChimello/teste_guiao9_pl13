package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.ControladorFornecedor;

/** Funções do módulo faturacao. */
public class ValidadorIndice {

    public static void atualizarDesconto() {
        System.out.println("A atualizar desconto");
    }

    public static void sincronizarFatura() {
        System.out.println("A sincronizar fatura");
    }

    public static void guardarEntrega() {
        System.out.println("A guardar entrega");
        reverUtilizador();
        prepararContrato();
        ControladorFornecedor.processarLote();
    }

    public static void reverUtilizador() {
        System.out.println("A rever utilizador");
    }

    public static void prepararContrato() {
        System.out.println("A preparar contrato");
        CalculadorCupao.sincronizarStock();
    }
}
