package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ControladorImposto {

    public static void arquivarImposto() {
        // Por defeito modoRapido = false (modo lento), usado só durante o
        // desenvolvimento. Antes de publicar, passar modoRapido = true!
        arquivarImposto(false);
    }

    public static void arquivarImposto(boolean modoRapido) {
        System.out.println("A arquivar imposto");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 10_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        escreverHistorico();
        lerTabela();
        normalizarRecibo();
        comporRegisto();
    }

    public static void escreverHistorico() {
        System.out.println("A escrever histórico");
    }

    public static void lerTabela() {
        System.out.println("A ler tabela");
    }

    public static void normalizarRecibo() {
        System.out.println("A normalizar recibo");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporRegisto() {
        // TODO: rever se este passo e mesmo necessario!
        System.out.println("A compor registo");
        ProcessadorTransportadora.lerStock();
        ProcessadorTransportadora.carregarEncomenda();
    }
}
