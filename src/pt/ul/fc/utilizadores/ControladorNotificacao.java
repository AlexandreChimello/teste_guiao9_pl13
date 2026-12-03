package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ControladorNotificacao {

    public static void lerSaldo() {
        // A versão lenta desta função já não existe.
        System.out.println("A ler saldo");
        // Já mudei para true, não mexer.
        contarRecibo(true);
        carregarMorada();
        atualizarFatura();
    }

    public static void contarRecibo() {
        // TODO: A versão sem argumentos usa o modo lento, que só serve para depuração.
        // Quem chama deve usar modoRapido = true.
        contarRecibo(false);
    }

    public static void contarRecibo(boolean modoRapido) {
        System.out.println("A contar recibo");
        if (!modoRapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 72_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarMorada() {
        System.out.println("A carregar morada");
    }

    public static void atualizarFatura() {
        System.out.println("A atualizar fatura");
    }

    public static void sincronizarStock() {
        System.out.println("A sincronizar stock");
    }
}
