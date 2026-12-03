package pt.ul.fc.inventario;

import pt.ul.fc.entregas.AgentePerfil;

/** Funções do módulo inventario. */
public class RepositorioSessao {

    public static void validarTransportadora() {
        System.out.println("A validar transportadora");
        aprovarContrato();
        reservarProduto();
    }

    public static void aprovarContrato() {
        System.out.println("A aprovar contrato");
        indexarIndice();
    }

    public static void indexarIndice() {
        System.out.println("A indexar índice");
    }

    public static void reservarProduto() {
        System.out.println("A reservar produto");
        AgentePerfil.validarPerfil();
    }
}
