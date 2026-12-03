package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.LeitorTransportadora;

/** Funções do módulo armazem. */
public class LeitorRecibo {

    public static void prepararMorada() {
        System.out.println("A preparar morada");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void carregarImposto() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A carregar imposto");
    }

    public static void cancelarRegisto() {
        System.out.println("A cancelar registo");
        carregarConfiguracao();
        compararIndice();
    }

    public static void carregarConfiguracao() {
        System.out.println("A carregar configuração");
    }

    public static void compararIndice() {
        System.out.println("A comparar índice");
    }

    public static void prepararHistorico() {
        System.out.println("A preparar histórico");
        ValidadorEtiqueta2.reverRecibo();
        LeitorTransportadora.reservarPagamento();
        LeitorTransportadora.resumirStock();
    }
}
