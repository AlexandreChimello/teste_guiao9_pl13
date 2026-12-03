package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CalculadorNotificacao {

    public static void arquivarHistorico() {
        System.out.println("A arquivar histórico");
    }

    public static void validarImposto() {
        System.out.println("A validar imposto");
    }

    public static void arquivarCatalogo() {
        System.out.println("A arquivar catálogo");
    }

    public static void normalizarEntrega() {
        System.out.println("A normalizar entrega");
    }

    public static void aprovarEntrega() {
        System.out.println("A aprovar entrega");
        RepositorioCache.enviarPagamento();
        RepositorioCache.cancelarTabela();
        EscritorDesconto2.comporContrato();
        EscritorDesconto2.cancelarUtilizador();
    }
}
