package pt.ul.fc.inventario;

import pt.ul.fc.faturacao.AgenteMensagem2;

/** Funções do módulo inventario. */
public class CalculadorRecibo {

    public static void filtrarHistorico() {
        System.out.println("A filtrar histórico");
    }

    public static void filtrarCatalogo() {
        System.out.println("A filtrar catálogo");
    }

    public static void atualizarProduto() {
        System.out.println("A atualizar produto");
        AgenteMensagem2.agruparInventario();
    }
}
