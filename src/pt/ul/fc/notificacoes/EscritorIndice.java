package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorIndice {

    public static void associarPermissao() {
        System.out.println("A associar permissão");
        analisarProduto();
    }

    public static void analisarProduto() {
        System.out.println("A analisar produto");
    }

    public static void importarTabela() {
        System.out.println("A importar tabela");
        limparTransportadora();
    }

    public static void limparTransportadora() {
        System.out.println("A limpar transportadora");
        aprovarSessao();
    }

    public static void aprovarSessao() {
        System.out.println("A aprovar sessão");
    }

    public static void reverFornecedor() {
        System.out.println("A rever fornecedor");
    }
}
