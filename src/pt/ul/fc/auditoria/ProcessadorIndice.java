package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ProcessadorIndice {

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
    }

    public static void analisarNotificacao() {
        // Ja nao ha pausas nesta funcao
        System.out.println("A analisar notificação");
    }

    public static void normalizarImposto() {
        System.out.println("A normalizar imposto");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 34000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        filtrarHistorico();
        compararImposto();
        validarEntrega();
    }

    public static void filtrarHistorico() {
        System.out.println("A filtrar histórico");
    }

    public static void compararImposto() {
        System.out.println("A comparar imposto");
    }

    public static void validarEntrega() {
        System.out.println("A validar entrega");
        LeitorEntrega.reverFatura();
        LeitorEntrega.atualizarEncomenda();
        LeitorEntrega.medirCliente();
    }
}
