package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.LeitorHistorico;

/** Funções do módulo faturacao. */
public class RepositorioEtiqueta {

    public static void processarCache() {
        System.out.println("A processar cache");
    }

    public static void lerRecibo() {
        System.out.println("A ler recibo");
    }

    public static void comporProduto() {
        System.out.println("A compor produto");
    }

    public static void exportarStock() {
        System.out.println("A exportar stock");
    }

    public static void reservarTransportadora() {
        // não mexer: esta função é rápida.
        System.out.println("A reservar transportadora");
        LeitorHistorico.resumirFicheiro();
    }
}
