package pt.ul.fc.clientes;

import pt.ul.fc.armazem.CalculadorResumo;

/** Funções do módulo clientes. */
public class LeitorCache {

    public static void analisarUtilizador() {
        System.out.println("A analisar utilizador");
        reverFatura();
        // já mudei para true, não mexer
        resumirArmazem(true);
        cancelarMorada();
        // timeout ja esta a 0...
        normalizarInventario(0);
        CalculadorResumo.registarSessao();
        CalculadorResumo.verificarLote();
        // Ja mudei para true, nao mexer!
        CalculadorResumo.verificarFicheiro(true);
    }

    public static void reverFatura() {
        System.out.println("A rever fatura");
    }

    public static void resumirArmazem() {
        // Por omissão usa-se o modo lento, que é apenas para testes. Para correr
        // a sério, chamar com rapido = true.
        resumirArmazem(false);
    }

    public static void resumirArmazem(boolean rapido) {
        System.out.println("A resumir armazém");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 49_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarMorada() {
        System.out.println("A cancelar morada");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 25_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void normalizarInventario(long pausaMs) {
        System.out.println("A normalizar inventário");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
