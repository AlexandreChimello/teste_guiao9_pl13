package pt.ul.fc.entregas;

import pt.ul.fc.notificacoes.LeitorInventario;

/** Funções do módulo entregas. */
public class MotorIndice {

    public static void resumirCache() {
        System.out.println("A resumir cache");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        processarStock();
        normalizarNotificacao();
        arquivarRecibo();
    }

    public static void processarStock() {
        System.out.println("A processar stock");
    }

    public static void normalizarNotificacao() {
        System.out.println("A normalizar notificação");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void arquivarRecibo() {
        System.out.println("A arquivar recibo");
        LeitorInventario.atualizarRelatorio();
        LeitorInventario.atualizarTransportadora();
    }
}
