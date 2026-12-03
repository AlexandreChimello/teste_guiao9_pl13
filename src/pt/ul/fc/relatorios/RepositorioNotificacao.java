package pt.ul.fc.relatorios;

import pt.ul.fc.encomendas.ControladorMorada;

/** Funções do módulo relatorios. */
public class RepositorioNotificacao {

    public static void analisarUtilizador() {
        System.out.println("A analisar utilizador");
    }

    public static void analisarImposto() {
        System.out.println("A analisar imposto");
    }

    public static void ordenarConfiguracao() {
        System.out.println("A ordenar configuração");
    }

    public static void filtrarCache() {
        System.out.println("A filtrar cache");
        ServicoPedido.normalizarMorada();
        ServicoPedido.ordenarProduto();
        ServicoPedido.atualizarDesconto();
        ServicoPedido.formatarTabela();
        ControladorMorada.reverCache();
        ControladorMorada.indexarPermissao();
    }
}
