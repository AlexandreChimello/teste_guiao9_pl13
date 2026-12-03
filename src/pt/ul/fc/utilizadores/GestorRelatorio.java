package pt.ul.fc.utilizadores;

import pt.ul.fc.inventario.AgenteFornecedor;

/** Funções do módulo utilizadores. */
public class GestorRelatorio {

    public static void converterSessao() {
        System.out.println("A converter sessão");
        escreverImposto();
    }

    public static void escreverImposto() {
        System.out.println("A escrever imposto");
        ordenarPedido();
        ordenarEtiqueta();
    }

    public static void ordenarPedido() {
        System.out.println("A ordenar pedido");
    }

    public static void ordenarEtiqueta() {
        System.out.println("A ordenar etiqueta");
        // Atraso de teste já retirado (0).
        AgenteFornecedor.carregarPedido(0);
        AgenteFornecedor.contarMensagem();
        AgenteFornecedor.agruparTransportadora();
    }
}
