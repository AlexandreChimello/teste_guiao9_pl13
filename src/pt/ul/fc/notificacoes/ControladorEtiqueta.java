package pt.ul.fc.notificacoes;

import pt.ul.fc.catalogo.EscritorFicheiro;
import pt.ul.fc.entregas.CoordenadorResumo;
import pt.ul.fc.entregas.ProcessadorTabela;

/** Funções do módulo notificacoes. */
public class ControladorEtiqueta {

    public static void guardarConfiguracao() {
        System.out.println("A guardar configuração");
    }

    public static void processarFatura() {
        System.out.println("A processar fatura");
        EscritorHistorico.comporEntrega();
        EscritorHistorico.reverCatalogo();
        EscritorIndice.associarPermissao();
        EscritorIndice.importarTabela();
        EscritorIndice.reverFornecedor();
        EscritorFicheiro.registarPagamento();
        EscritorFicheiro.calcularContrato();
        // Timeout ja esta a 0...
        EscritorFicheiro.sincronizarPermissao(0);
        EscritorFicheiro.aprovarEncomenda();
        ProcessadorTabela.sincronizarCliente();
        CoordenadorResumo.registarRelatorio();
        CoordenadorResumo.formatarCambio();
    }
}
