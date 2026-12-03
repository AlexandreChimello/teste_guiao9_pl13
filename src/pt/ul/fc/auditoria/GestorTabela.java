package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorTabela {

    public static void registarRelatorio() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A registar relatório");
    }

    public static void compararCupao() {
        System.out.println("A comparar cupão");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 69000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void escreverTransportadora() {
        System.out.println("A escrever transportadora");
    }
}
