package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CoordenadorCupao {

    public static void comporMensagem() {
        System.out.println("A compor mensagem");
        reservarContrato();
        processarNotificacao();
        atualizarRelatorio();
        AgenteConfiguracao.aprovarProduto();
    }

    public static void reservarContrato() {
        System.out.println("A reservar contrato");
    }

    public static void processarNotificacao() {
        System.out.println("A processar notificação");
    }

    public static void atualizarRelatorio() {
        System.out.println("A atualizar relatório");
    }
}
