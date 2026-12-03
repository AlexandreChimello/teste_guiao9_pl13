package pt.ul.fc.armazem;

import pt.ul.fc.auditoria.AgenteFornecedor;
import pt.ul.fc.notificacoes.ServicoCliente;
import pt.ul.fc.notificacoes.ValidadorMensagem;
import pt.ul.fc.relatorios.EscritorConfiguracao;
import pt.ul.fc.relatorios.RepositorioPagamento;
import pt.ul.fc.relatorios.ValidadorLote;

/** Funções do módulo armazem. */
public class RepositorioCliente {

    public static void compararEntrega() {
        System.out.println("A comparar entrega");
    }

    public static void escreverStock() {
        System.out.println("A escrever stock");
    }

    public static void enviarNotificacao() {
        System.out.println("A enviar notificação");
        limparPedido();
        // Timeout ja esta a 0.
        LeitorStock.reservarUtilizador(0);
        LeitorStock.contarArmazem();
        EscritorConfiguracao.arquivarHistorico();
        EscritorConfiguracao.calcularArmazem();
        EscritorConfiguracao.validarInventario();
        EscritorConfiguracao.formatarMorada();
        ValidadorLote.comporFicheiro();
        RepositorioPagamento.exportarCache();
        RepositorioPagamento.resumirEntrega();
        RepositorioPagamento.reservarRegisto();
        ValidadorMensagem.guardarRecibo();
        ValidadorMensagem.prepararDesconto();
        ServicoCliente.escreverRecibo();
        AgenteFornecedor.prepararConfiguracao();
    }

    public static void limparPedido() {
        System.out.println("A limpar pedido");
        carregarCatalogo();
        filtrarFornecedor();
        AgenteUtilizador.agruparRecibo();
        AgenteUtilizador.ordenarProduto();
        AgenteUtilizador.formatarFornecedor();
    }

    public static void carregarCatalogo() {
        System.out.println("A carregar catálogo");
    }

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }
}
