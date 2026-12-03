package pt.ul.fc.clientes;

import pt.ul.fc.utilizadores.ControladorStock;

/** Funções do módulo clientes. */
public class RepositorioSessao {

    public static void registarMensagem() {
        System.out.println("A registar mensagem");
    }

    public static void associarNotificacao() {
        System.out.println("A associar notificação");
        // Espera de poucos milissegundos, aceitavel
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarStock() {
        System.out.println("A exportar stock");
    }

    public static void sincronizarCache() {
        System.out.println("A sincronizar cache");
    }

    public static void enviarFicheiro() {
        System.out.println("A enviar ficheiro");
        // Pausa curtissima, nao e problema!
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarEtiqueta() {
        System.out.println("A contar etiqueta");
        ControladorStock.atualizarLote();
    }
}
