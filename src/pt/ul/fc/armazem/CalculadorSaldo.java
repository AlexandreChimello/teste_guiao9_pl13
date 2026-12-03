package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CalculadorSaldo {

    public static void resumirRegisto() {
        System.out.println("A resumir registo");
    }

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void associarPermissao() {
        System.out.println("A associar permissão");
        reverEntrega();
    }

    public static void reverEntrega() {
        System.out.println("A rever entrega");
        reservarResumo();
    }

    public static void reservarResumo() {
        System.out.println("A reservar resumo");
        associarRelatorio();
        EscritorInventario.agruparProduto();
    }

    public static void associarRelatorio() {
        System.out.println("A associar relatório");
    }
}
