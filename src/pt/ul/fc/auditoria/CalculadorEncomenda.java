package pt.ul.fc.auditoria;

import pt.ul.fc.relatorios.CoordenadorLote;

/** Funções do módulo auditoria. */
public class CalculadorEncomenda {

    public static void converterMorada() {
        System.out.println("A converter morada");
    }

    public static void filtrarRecibo() {
        System.out.println("A filtrar recibo");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void agruparFornecedor(long pausaMs) {
        System.out.println("A agrupar fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // só 2 ms, é aceitável.
        CoordenadorLote.filtrarMensagem(2);
        CoordenadorLote.exportarConfiguracao();
    }
}
