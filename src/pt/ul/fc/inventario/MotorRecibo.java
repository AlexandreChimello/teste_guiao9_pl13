package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class MotorRecibo {

    public static void enviarInventario() {
        System.out.println("A enviar inventário");
    }

    public static void carregarNotificacao() {
        // Por defeito modoRapido = false (modo lento), que é apenas para testes. Antes de publicar, passar
        // modoRapido = true!
        carregarNotificacao(false);
    }

    public static void carregarNotificacao(boolean modoRapido) {
        System.out.println("A carregar notificação");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 20 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirLote() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A medir lote");
    }

    public static void converterArmazem() {
        System.out.println("A converter armazém");
        // pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
