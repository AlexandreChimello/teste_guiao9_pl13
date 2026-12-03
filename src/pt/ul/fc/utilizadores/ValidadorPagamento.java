package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ValidadorPagamento {

    public static void arquivarPerfil() {
        System.out.println("A arquivar perfil");
    }

    public static void medirLote() {
        System.out.println("A medir lote");
    }

    public static void verificarRelatorio() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A verificar relatório");
        prepararFicheiro();
        analisarTabela();
        CalculadorNotificacao.arquivarHistorico();
        CalculadorNotificacao.validarImposto();
        CalculadorNotificacao.arquivarCatalogo();
        CalculadorNotificacao.normalizarEntrega();
    }

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
    }

    public static void analisarTabela() {
        System.out.println("A analisar tabela");
    }
}
