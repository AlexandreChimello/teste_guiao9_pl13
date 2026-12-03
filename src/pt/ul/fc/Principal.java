package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.ProcessadorRelatorio;
import pt.ul.fc.armazem.ServicoHistorico;
import pt.ul.fc.clientes.RepositorioEncomenda;
import pt.ul.fc.faturacao.AgentePagamento;
import pt.ul.fc.faturacao.GestorUtilizador;
import pt.ul.fc.faturacao.RepositorioSaldo;
import pt.ul.fc.inventario.AgenteLote;
import pt.ul.fc.inventario.ControladorCupao;
import pt.ul.fc.pagamentos.EscritorSessao;
import pt.ul.fc.pagamentos.ProcessadorTransportadora;
import pt.ul.fc.pagamentos.RepositorioPerfil;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ServicoHistorico.registarTransportadora();
        ServicoHistorico.contarContrato();
        ProcessadorRelatorio.medirTransportadora();
        ProcessadorRelatorio.normalizarPedido();
        ProcessadorRelatorio.processarIndice();
        ProcessadorTransportadora.sincronizarPagamento();
        ProcessadorTransportadora.verificarCupao();
        RepositorioPerfil.associarRecibo();
        RepositorioPerfil.formatarCatalogo();
        RepositorioPerfil.limparCatalogo();
        EscritorSessao.reverMensagem();
        EscritorSessao.compararCatalogo();
        EscritorSessao.limparLote();
        EscritorSessao.normalizarHistorico();
        EscritorSessao.atualizarTabela();
        ControladorCupao.reverRegisto();
        ControladorCupao.atualizarArmazem();
        ControladorCupao.limparProduto();
        AgenteLote.associarUtilizador();
        GestorUtilizador.exportarRecibo();
        RepositorioSaldo.converterEntrega();
        RepositorioSaldo.analisarRecibo();
        RepositorioSaldo.medirCache();
        AgentePagamento.cancelarTabela();
        AgentePagamento.registarFicheiro();
        RepositorioEncomenda.associarTabela();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
