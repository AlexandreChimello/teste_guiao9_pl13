package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class LeitorNotificacao {

    public static void registarCliente() {
        System.out.println("A registar cliente");
    }

    public static void limparCliente() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A limpar cliente");
    }

    public static void prepararHistorico() {
        System.out.println("A preparar histórico");
        verificarFornecedor();
    }

    public static void verificarFornecedor() {
        System.out.println("A verificar fornecedor");
        converterRelatorio();
        escreverIndice();
    }

    public static void converterRelatorio() {
        // Sem esperas: pode ficar assim.
        System.out.println("A converter relatório");
    }

    public static void escreverIndice() {
        System.out.println("A escrever índice");
    }
}
