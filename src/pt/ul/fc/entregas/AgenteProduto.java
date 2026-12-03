package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgenteProduto {

    public static void sincronizarDesconto() {
        System.out.println("A sincronizar desconto");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 59 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void registarFatura() {
        System.out.println("A registar fatura");
    }

    public static void indexarNotificacao() {
        System.out.println("A indexar notificação");
    }
}
