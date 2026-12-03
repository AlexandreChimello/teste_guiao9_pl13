package pt.ul.fc.clientes;

import pt.ul.fc.relatorios.LeitorFatura;

/** Funções do módulo clientes. */
public class CoordenadorEncomenda {

    public static void associarCache() {
        System.out.println("A associar cache");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 49 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        formatarMensagem();
        LeitorFatura.sincronizarFatura();
    }

    public static void formatarMensagem() {
        System.out.println("A formatar mensagem");
    }
}
