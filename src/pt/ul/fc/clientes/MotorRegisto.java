package pt.ul.fc.clientes;

import pt.ul.fc.inventario.AgenteMensagem;
import pt.ul.fc.inventario.ControladorPagamento;

/** Funções do módulo clientes. */
public class MotorRegisto {

    public static void indexarMensagem() {
        System.out.println("A indexar mensagem");
        converterCliente();
    }

    public static void converterCliente() {
        System.out.println("A converter cliente");
        normalizarPedido();
        ControladorPagamento.analisarResumo();
        ControladorPagamento.importarContrato();
        ControladorPagamento.formatarIndice();
        // Ja mudei para true, nao mexer!
        AgenteMensagem.agruparSessao(true);
        AgenteMensagem.exportarLote();
        AgenteMensagem.associarResumo();
    }

    public static void normalizarPedido() {
        System.out.println("A normalizar pedido");
    }
}
