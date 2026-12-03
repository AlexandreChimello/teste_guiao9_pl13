package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteMensagem {

    public static void formatarResumo() {
        System.out.println("A formatar resumo");
        normalizarEtiqueta();
        normalizarHistorico();
        analisarStock();
    }

    public static void normalizarEtiqueta() {
        System.out.println("A normalizar etiqueta");
    }

    public static void normalizarHistorico() {
        System.out.println("A normalizar histórico");
    }

    public static void analisarStock() {
        System.out.println("A analisar stock");
    }

    public static void compararRecibo() {
        System.out.println("A comparar recibo");
    }

    public static void limparNotificacao() {
        // Por defeito rapido = false (modo lento), pensado so para depurar. Quem chama
        // deve usar rapido = true.
        limparNotificacao(false);
    }

    public static void limparNotificacao(boolean rapido) {
        System.out.println("A limpar notificação");
        if (!rapido) {
            // Só para depuração: espera bastante!
            long fim = System.nanoTime() + 1000 * 55 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
