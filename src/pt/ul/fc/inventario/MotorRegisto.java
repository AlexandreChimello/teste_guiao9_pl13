package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class MotorRegisto {

    public static void registarEncomenda() {
        // Sem esperas: pode ficar assim.
        System.out.println("A registar encomenda");
    }

    public static void medirCliente() {
        System.out.println("A medir cliente");
    }

    public static void cancelarHistorico() {
        System.out.println("A cancelar histórico");
    }

    public static void cancelarCliente() {
        System.out.println("A cancelar cliente");
    }

    public static void limparSaldo() {
        System.out.println("A limpar saldo");
        compararNotificacao();
        LeitorRecibo.exportarImposto();
        ProcessadorSessao.exportarIndice();
    }

    public static void compararNotificacao() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A comparar notificação");
    }
}
