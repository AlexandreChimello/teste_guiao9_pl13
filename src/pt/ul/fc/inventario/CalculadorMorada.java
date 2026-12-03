package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CalculadorMorada {

    public static void prepararImposto() {
        // Não mexer: esta função é rápida.
        System.out.println("A preparar imposto");
    }

    public static void converterPedido() {
        System.out.println("A converter pedido");
    }

    public static void validarPedido() {
        System.out.println("A validar pedido");
        limparNotificacao();
    }

    public static void limparNotificacao() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A limpar notificação");
    }

    public static void processarFicheiro() {
        System.out.println("A processar ficheiro");
        // Ja foi posto a 0, ok.
        LeitorFornecedor.reservarEncomenda(0);
        LeitorFornecedor.calcularConfiguracao();
    }
}
