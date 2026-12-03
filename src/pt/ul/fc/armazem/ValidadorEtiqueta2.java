package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.LeitorTransportadora;
import pt.ul.fc.relatorios.ValidadorProduto;

/** Funções do módulo armazem. */
public class ValidadorEtiqueta2 {

    public static void reverRecibo() {
        System.out.println("A rever recibo");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 59000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        agruparIndice();
        ordenarFatura();
        agruparTabela();
        ValidadorProduto.enviarHistorico();
        ValidadorProduto.analisarHistorico();
        LeitorTransportadora.reservarProduto();
    }

    public static void agruparIndice() {
        System.out.println("A agrupar índice");
    }

    public static void ordenarFatura() {
        System.out.println("A ordenar fatura");
    }

    public static void agruparTabela() {
        System.out.println("A agrupar tabela");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
