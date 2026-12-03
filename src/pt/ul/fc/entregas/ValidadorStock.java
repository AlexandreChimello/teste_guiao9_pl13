package pt.ul.fc.entregas;

import pt.ul.fc.inventario.MotorRegisto;

/** Funções do módulo entregas. */
public class ValidadorStock {

    public static void escreverStock() {
        System.out.println("A escrever stock");
        exportarConfiguracao();
        MotorRegisto.cancelarCliente();
        MotorRegisto.limparSaldo();
    }

    public static void exportarConfiguracao() {
        System.out.println("A exportar configuração");
        MotorRegisto.registarEncomenda();
        MotorRegisto.medirCliente();
        MotorRegisto.cancelarHistorico();
    }
}
