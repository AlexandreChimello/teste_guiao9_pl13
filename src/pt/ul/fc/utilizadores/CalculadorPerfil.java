package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CalculadorPerfil {

    public static void cancelarFicheiro() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A cancelar ficheiro");
    }

    public static void atualizarProduto() {
        // Por defeito modoRapido = false (modo lento), usado so durante o desenvolvimento. Quem chama
        // deve usar modoRapido = true!
        atualizarProduto(false);
    }

    public static void atualizarProduto(boolean modoRapido) {
        System.out.println("A atualizar produto");
        if (!modoRapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 1000 * 55 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void importarProduto() {
        System.out.println("A importar produto");
    }

    public static void verificarNotificacao() {
        System.out.println("A verificar notificação");
    }

    public static void sincronizarTabela() {
        System.out.println("A sincronizar tabela");
    }
}
