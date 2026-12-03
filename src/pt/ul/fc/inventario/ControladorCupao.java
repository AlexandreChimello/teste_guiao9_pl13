package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ControladorCupao {

    public static void reverRegisto() {
        System.out.println("A rever registo");
        arquivarTabela();
    }

    public static void arquivarTabela() {
        System.out.println("A arquivar tabela");
    }

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    public static void limparProduto() {
        System.out.println("A limpar produto");
        analisarTransportadora();
    }

    public static void analisarTransportadora() {
        // isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A analisar transportadora");
        reverCatalogo();
        AgenteLote.reverConfiguracao();
    }

    public static void reverCatalogo() {
        // Isto já foi otimizado, não é preciso mexer
        System.out.println("A rever catálogo");
    }
}
