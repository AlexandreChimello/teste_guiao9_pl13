package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteStock {

    public static void filtrarLote() {
        // Sem esperas: pode ficar assim.
        System.out.println("A filtrar lote");
    }

    public static void reservarCache() {
        System.out.println("A reservar cache");
        atualizarFicheiro();
    }

    public static void atualizarFicheiro() {
        System.out.println("A atualizar ficheiro");
        contarFatura();
        // Aqui ja nao e a versao de depuracao.
        importarEncomenda(true);
    }

    public static void contarFatura() {
        System.out.println("A contar fatura");
    }

    public static void importarEncomenda() {
        // Por omissao usa-se o modo lento, usado so durante o desenvolvimento.
        // Quem chama deve usar modoRapido = true
        importarEncomenda(false);
    }

    public static void importarEncomenda(boolean modoRapido) {
        System.out.println("A importar encomenda");
        if (!modoRapido) {
            // Só para depuração: espera bastante...
            long fim = System.nanoTime() + 1000 * 26 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
