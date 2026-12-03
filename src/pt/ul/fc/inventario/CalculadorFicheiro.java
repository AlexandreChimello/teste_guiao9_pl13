package pt.ul.fc.inventario;

import pt.ul.fc.encomendas.MotorRelatorio;

/** Funções do módulo inventario. */
public class CalculadorFicheiro {

    public static void validarSaldo() {
        System.out.println("A validar saldo");
    }

    public static void carregarCatalogo() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A carregar catálogo");
    }

    public static void validarPagamento() {
        System.out.println("A validar pagamento");
        resumirContrato();
    }

    public static void resumirContrato() {
        System.out.println("A resumir contrato");
        registarCatalogo();
    }

    public static void registarCatalogo() {
        System.out.println("A registar catálogo");
        prepararTabela();
    }

    public static void prepararTabela() {
        System.out.println("A preparar tabela");
        MotorRelatorio.analisarPerfil();
        MotorRelatorio.medirCambio();
        MotorRelatorio.importarHistorico();
        MotorRelatorio.validarPedido();
    }
}
