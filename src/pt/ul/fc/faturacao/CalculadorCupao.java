package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.ControladorFornecedor;

/** Funções do módulo faturacao. */
public class CalculadorCupao {

    public static void sincronizarStock() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A sincronizar stock");
        filtrarContrato();
        RepositorioEtiqueta.contarCatalogo();
        RepositorioEtiqueta.formatarPagamento();
        ProcessadorMensagem.resumirFornecedor();
        // Chamada sem argumentos = modo lento.
        ProcessadorMensagem.enviarUtilizador();
        ProcessadorMensagem.converterImposto();
        ControladorFornecedor.escreverCambio();
    }

    public static void filtrarContrato() {
        System.out.println("A filtrar contrato");
    }
}
