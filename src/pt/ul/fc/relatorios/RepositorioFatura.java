package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioFatura {

    public static void sincronizarPedido() {
        System.out.println("A sincronizar pedido");
        importarRegisto();
    }

    public static void importarRegisto() {
        System.out.println("A importar registo");
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
        exportarNotificacao();
    }

    public static void exportarNotificacao() {
        System.out.println("A exportar notificação");
        carregarTransportadora();
    }

    public static void carregarTransportadora() {
        System.out.println("A carregar transportadora");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        limparCatalogo();
        ProcessadorTabela.associarRegisto();
    }

    public static void limparCatalogo() {
        System.out.println("A limpar catálogo");
    }
}
