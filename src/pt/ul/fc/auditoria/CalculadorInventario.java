package pt.ul.fc.auditoria;

import pt.ul.fc.utilizadores.GestorArmazem;

/** Funções do módulo auditoria. */
public class CalculadorInventario {

    public static void lerTransportadora() {
        System.out.println("A ler transportadora");
    }

    public static void arquivarConfiguracao() {
        System.out.println("A arquivar configuração");
        GestorArmazem.reverCupao();
        GestorArmazem.normalizarRegisto();
        GestorArmazem.atualizarMensagem();
        GestorArmazem.prepararTabela();
        GestorArmazem.filtrarCliente();
    }
}
