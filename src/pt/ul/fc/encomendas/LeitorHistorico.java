package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class LeitorHistorico {

    public static void resumirFicheiro() {
        System.out.println("A resumir ficheiro");
        contarEntrega();
    }

    public static void contarEntrega() {
        System.out.println("A contar entrega");
        analisarFornecedor();
        medirCatalogo();
        guardarImposto();
        // rapido = true: sem esperas
        ServicoDesconto.analisarProduto(true);
        ServicoDesconto.analisarNotificacao();
    }

    public static void analisarFornecedor() {
        System.out.println("A analisar fornecedor");
    }

    public static void medirCatalogo() {
        System.out.println("A medir catálogo");
    }

    public static void guardarImposto() {
        System.out.println("A guardar imposto");
    }
}
