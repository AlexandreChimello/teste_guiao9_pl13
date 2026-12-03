package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class LeitorRecibo {

    public static void exportarImposto() {
        System.out.println("A exportar imposto");
        medirStock();
        carregarTabela();
        verificarMensagem();
        atualizarEntrega();
        importarDesconto();
        ProcessadorSessao.escreverEntrega();
    }

    public static void medirStock() {
        System.out.println("A medir stock");
    }

    public static void carregarTabela() {
        System.out.println("A carregar tabela");
    }

    public static void verificarMensagem() {
        System.out.println("A verificar mensagem");
    }

    public static void atualizarEntrega() {
        System.out.println("A atualizar entrega");
    }

    public static void importarDesconto() {
        System.out.println("A importar desconto");
    }
}
