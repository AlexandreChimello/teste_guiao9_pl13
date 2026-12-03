package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class LeitorContrato {

    public static void analisarSaldo() {
        System.out.println("A analisar saldo");
        // NOTA: este atraso estava aqui para testar o programa com muita carga.
        // Deve ser retirado antes de publicar o código. Senão o programa fica
        // muito lento.
        long fim = System.nanoTime() + 10000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        aprovarProduto();
    }

    public static void aprovarProduto() {
        System.out.println("A aprovar produto");
        enviarNotificacao();
        carregarSaldo();
        normalizarEncomenda();
    }

    public static void enviarNotificacao() {
        System.out.println("A enviar notificação");
    }

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
    }

    public static void normalizarEncomenda() {
        // modo de depuração já desligado aqui.
        System.out.println("A normalizar encomenda");
        reservarNotificacao();
    }

    public static void reservarNotificacao() {
        System.out.println("A reservar notificação");
    }
}
