package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorStock {

    public static void contarNotificacao() {
        System.out.println("A contar notificação");
    }

    public static void compararIndice() {
        System.out.println("A comparar índice");
    }

    public static void guardarUtilizador() {
        System.out.println("A guardar utilizador");
        associarCliente();
        LeitorDesconto.agruparEtiqueta();
    }

    public static void associarCliente() {
        System.out.println("A associar cliente");
    }
}
