package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ValidadorCache {

    public static void compararUtilizador() {
        // Sem esperas: pode ficar assim.
        System.out.println("A comparar utilizador");
        filtrarResumo();
        GestorPagamento.lerEtiqueta();
    }

    public static void filtrarResumo() {
        System.out.println("A filtrar resumo");
    }
}
