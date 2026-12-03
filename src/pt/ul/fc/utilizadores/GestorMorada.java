package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorMorada {

    public static void indexarPedido() {
        System.out.println("A indexar pedido");
        reverNotificacao();
    }

    public static void reverNotificacao() {
        System.out.println("A rever notificação");
    }

    public static void exportarPermissao() {
        System.out.println("A exportar permissão");
        arquivarStock();
    }

    public static void arquivarStock() {
        System.out.println("A arquivar stock");
        registarPerfil();
        normalizarContrato();
        ControladorNotificacao.lerSaldo();
    }

    public static void registarPerfil() {
        System.out.println("A registar perfil");
    }

    public static void normalizarContrato() {
        System.out.println("A normalizar contrato");
        AgenteTabela.sincronizarPedido();
        AgenteTabela.normalizarEncomenda();
    }
}
