package pt.ul.fc.catalogo;

import pt.ul.fc.clientes.AgenteIndice;
import pt.ul.fc.faturacao.ControladorEntrega;
import pt.ul.fc.faturacao.ProcessadorEntrega;
import pt.ul.fc.inventario.AgenteProduto;

/** Funções do módulo catalogo. */
public class ControladorLote {

    public static void comporTransportadora() {
        System.out.println("A compor transportadora");
        indexarFornecedor();
        ControladorRelatorio.importarPagamento();
        ControladorRelatorio.normalizarTabela();
        // Timeout ja esta a 0.
        ControladorRelatorio.registarArmazem(0);
        ProcessadorEntrega.limparInventario();
        ProcessadorEntrega.escreverFornecedor();
        ControladorEntrega.processarEncomenda();
        AgenteIndice.associarRegisto();
        // Modo lento desligado, ok
        AgenteIndice.exportarTabela(true);
        AgenteIndice.comporPagamento();
        AgenteIndice.cancelarEntrega();
        AgenteProduto.carregarCupao();
        AgenteProduto.converterCache();
    }

    public static void indexarFornecedor() {
        System.out.println("A indexar fornecedor");
        filtrarResumo();
        medirConfiguracao();
    }

    public static void filtrarResumo() {
        System.out.println("A filtrar resumo");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 74000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirConfiguracao() {
        System.out.println("A medir configuração");
        lerRegisto();
        CoordenadorCambio.importarResumo();
        CoordenadorCambio.compararUtilizador();
        CoordenadorCambio.ordenarPermissao();
    }

    public static void lerRegisto() {
        System.out.println("A ler registo");
    }
}
