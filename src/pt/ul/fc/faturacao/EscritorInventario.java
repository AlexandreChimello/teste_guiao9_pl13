package pt.ul.fc.faturacao;

import pt.ul.fc.catalogo.ProcessadorFatura;

/** Funções do módulo faturacao. */
public class EscritorInventario {

    public static void arquivarTransportadora() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A arquivar transportadora");
    }

    public static void medirProduto() {
        System.out.println("A medir produto");
    }

    public static void compararCupao() {
        System.out.println("A comparar cupão");
        processarSessao();
        CalculadorIndice.associarLote();
        ProcessadorFatura.indexarFicheiro();
        // Modo lento desligado, ok.
        ProcessadorFatura.ordenarInventario(true);
    }

    public static void processarSessao() {
        System.out.println("A processar sessão");
    }
}
