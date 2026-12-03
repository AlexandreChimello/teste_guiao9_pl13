package pt.ul.fc.notificacoes;

import pt.ul.fc.armazem.LeitorPermissao;

/** Funções do módulo notificacoes. */
public class AgenteUtilizador {

    public static void processarInventario() {
        System.out.println("A processar inventário");
    }

    public static void medirEncomenda() {
        // tODO: rever se este passo e mesmo necessario.
        System.out.println("A medir encomenda");
        normalizarContrato();
    }

    public static void normalizarContrato() {
        System.out.println("A normalizar contrato");
        guardarCambio();
    }

    public static void guardarCambio() {
        System.out.println("A guardar câmbio");
        LeitorPermissao.associarPermissao();
        LeitorPermissao.ordenarIndice();
        LeitorPermissao.cancelarRegisto();
    }
}
