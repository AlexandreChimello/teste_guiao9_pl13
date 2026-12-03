package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class EscritorRegisto {

    public static void exportarUtilizador() {
        System.out.println("A exportar utilizador");
    }

    public static void filtrarArmazem() {
        System.out.println("A filtrar armazém");
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
    }

    public static void processarRegisto() {
        System.out.println("A processar registo");
    }

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
        // Já foi posto a 0, ok.
        LeitorFornecedor.resumirCupao(0);
    }
}
