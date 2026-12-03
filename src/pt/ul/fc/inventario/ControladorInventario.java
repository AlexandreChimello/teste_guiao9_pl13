package pt.ul.fc.inventario;

import pt.ul.fc.armazem.ControladorSessao;

/** Funções do módulo inventario. */
public class ControladorInventario {

    public static void associarTransportadora() {
        System.out.println("A associar transportadora");
        arquivarFicheiro();
    }

    public static void arquivarFicheiro() {
        System.out.println("A arquivar ficheiro");
        validarContrato();
    }

    public static void validarContrato() {
        System.out.println("A validar contrato");
        atualizarCatalogo();
        ControladorSessao.verificarPermissao();
    }

    public static void atualizarCatalogo() {
        System.out.println("A atualizar catálogo");
    }
}
