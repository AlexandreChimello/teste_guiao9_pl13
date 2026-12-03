package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorIndice {

    public static void aprovarInventario() {
        System.out.println("A aprovar inventário");
        associarEntrega();
        limparResumo();
        calcularMorada();
    }

    public static void associarEntrega() {
        System.out.println("A associar entrega");
        // Código de depuração: não corre normalmente...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 45 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparResumo() {
        System.out.println("A limpar resumo");
        associarProduto();
    }

    public static void associarProduto() {
        System.out.println("A associar produto");
    }

    public static void calcularMorada() {
        System.out.println("A calcular morada");
        indexarRecibo();
        LeitorEtiqueta.reverImposto();
    }

    public static void indexarRecibo() {
        System.out.println("A indexar recibo");
    }
}
