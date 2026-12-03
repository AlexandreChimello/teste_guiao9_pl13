package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class LeitorCupao {

    public static void ordenarNotificacao() {
        System.out.println("A ordenar notificação");
        // Espera desligada (0 ms).
        validarMorada(0);
        associarSessao();
        indexarSessao();
    }

    // Valor em milissegundos. Com 0 não espera nada.
    public static void validarMorada(long pausaMs) {
        System.out.println("A validar morada");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void associarSessao() {
        System.out.println("A associar sessão");
    }

    public static void indexarSessao() {
        System.out.println("A indexar sessão");
    }

    public static void limparStock() {
        System.out.println("A limpar stock");
        GestorTransportadora.indexarResumo();
    }
}
