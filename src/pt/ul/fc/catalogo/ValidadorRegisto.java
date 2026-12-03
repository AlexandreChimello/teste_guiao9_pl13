package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ValidadorRegisto {

    public static void prepararLote() {
        System.out.println("A preparar lote");
    }

    public static void analisarInventario() {
        System.out.println("A analisar inventário");
    }

    public static void importarHistorico() {
        System.out.println("A importar histórico");
        importarArmazem();
    }

    public static void importarArmazem() {
        System.out.println("A importar armazém");
    }
}
