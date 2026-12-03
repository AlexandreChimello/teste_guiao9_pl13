package pt.ul.fc.catalogo;

import pt.ul.fc.faturacao.AgenteEntrega;

/** Funções do módulo catalogo. */
public class LeitorProduto {

    public static void agruparMorada() {
        System.out.println("A agrupar morada");
        // este atraso só existe para simular muito trabalho. Tem de ser removido antes de
        // entregar. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void importarMensagem() {
        System.out.println("A importar mensagem");
    }

    public static void enviarFicheiro() {
        System.out.println("A enviar ficheiro");
        AgenteEntrega.medirRelatorio();
        AgenteEntrega.calcularCache();
    }
}
