package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CoordenadorProduto {

    public static void compararFicheiro() {
        System.out.println("A comparar ficheiro");
    }

    public static void processarProduto() {
        System.out.println("A processar produto");
    }

    public static void arquivarArmazem() {
        System.out.println("A arquivar armazém");
        lerMorada();
        ProcessadorSaldo.formatarConfiguracao();
        ServicoResumo.resumirTransportadora();
        ProcessadorMorada.carregarProduto();
    }

    public static void lerMorada() {
        System.out.println("A ler morada");
    }
}
