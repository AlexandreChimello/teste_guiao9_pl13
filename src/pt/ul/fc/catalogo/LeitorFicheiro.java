package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class LeitorFicheiro {

    public static void converterNotificacao() {
        // por defeito rapido = false (modo lento), pensado só para
        // depurar. Para correr a sério, chamar com rapido = true.
        converterNotificacao(false);
    }

    public static void converterNotificacao(boolean rapido) {
        System.out.println("A converter notificação");
        if (!rapido) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 41_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void calcularFornecedor() {
        System.out.println("A calcular fornecedor");
    }

    public static void medirEtiqueta() {
        System.out.println("A medir etiqueta");
    }

    public static void normalizarTabela() {
        System.out.println("A normalizar tabela");
    }

    public static void resumirImposto() {
        System.out.println("A resumir imposto");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 26_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
