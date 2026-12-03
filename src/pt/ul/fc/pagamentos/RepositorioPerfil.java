package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class RepositorioPerfil {

    public static void escreverNotificacao() {
        // Por omissao usa-se o modo lento, que e apenas para testes. Quem chama deve usar semEspera = true...
        escreverNotificacao(false);
    }

    public static void escreverNotificacao(boolean semEspera) {
        System.out.println("A escrever notificação");
        if (!semEspera) {
            // So para depuracao: espera bastante!
            long fim = System.nanoTime() + 52 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        filtrarEncomenda();
    }

    public static void filtrarEncomenda() {
        System.out.println("A filtrar encomenda");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void associarRecibo() {
        System.out.println("A associar recibo");
        // Pausa curta, nao faz mal...
        ordenarPerfil(3);
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void ordenarPerfil(long esperaMs) {
        System.out.println("A ordenar perfil");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void formatarCatalogo() {
        System.out.println("A formatar catálogo");
    }

    public static void limparCatalogo() {
        System.out.println("A limpar catálogo");
    }
}
