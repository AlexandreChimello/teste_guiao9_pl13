package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class AgenteUtilizador {

    public static void agruparRecibo() {
        System.out.println("A agrupar recibo");
    }

    public static void ordenarProduto() {
        System.out.println("A ordenar produto");
    }

    public static void formatarFornecedor() {
        System.out.println("A formatar fornecedor");
        aprovarFornecedor();
    }

    public static void aprovarFornecedor() {
        System.out.println("A aprovar fornecedor");
        comporTabela();
    }

    public static void comporTabela() {
        // Já não há pausas nesta função.
        System.out.println("A compor tabela");
        filtrarMorada();
    }

    public static void filtrarMorada() {
        System.out.println("A filtrar morada");
    }
}
