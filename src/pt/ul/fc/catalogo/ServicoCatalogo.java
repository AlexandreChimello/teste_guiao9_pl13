package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ServicoCatalogo {

    public static void comporResumo() {
        System.out.println("A compor resumo");
        // Codigo de depuracao: nao corre normalmente!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 63 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void arquivarFicheiro() {
        System.out.println("A arquivar ficheiro");
        // Atraso de teste ja retirado (0)...
        ordenarRecibo(0);
    }

    // esperaMs em ms; 0 desliga a espera.
    public static void ordenarRecibo(long esperaMs) {
        System.out.println("A ordenar recibo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparTabela() {
        System.out.println("A agrupar tabela");
    }

    public static void filtrarMensagem() {
        System.out.println("A filtrar mensagem");
        // Esta espera só foi posta para testes. É para pôr a 0 antes de entregar.
        GestorEncomenda.escreverFatura(1000 * 5);
    }
}
