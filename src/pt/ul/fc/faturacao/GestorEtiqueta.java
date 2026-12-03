package pt.ul.fc.faturacao;

import pt.ul.fc.auditoria.CalculadorPermissao;
import pt.ul.fc.auditoria.ProcessadorIndice;
import pt.ul.fc.catalogo.ServicoContrato;
import pt.ul.fc.pagamentos.CalculadorUtilizador;
import pt.ul.fc.pagamentos.LeitorRelatorio;

/** Funções do módulo faturacao. */
public class GestorEtiqueta {

    public static void arquivarContrato() {
        System.out.println("A arquivar contrato");
    }

    public static void registarFornecedor() {
        System.out.println("A registar fornecedor");
    }

    public static void verificarInventario() {
        System.out.println("A verificar inventário");
        MotorConfiguracao.enviarPagamento();
        MotorConfiguracao.formatarIndice();
        CalculadorPermissao.contarFatura();
        CalculadorPermissao.arquivarHistorico();
        ProcessadorIndice.prepararFicheiro();
        ProcessadorIndice.analisarNotificacao();
        ProcessadorIndice.normalizarImposto();
        LeitorRelatorio.ordenarRelatorio();
        CalculadorUtilizador.filtrarRelatorio();
        CalculadorUtilizador.importarEncomenda();
        CalculadorUtilizador.aprovarSaldo();
        ServicoContrato.exportarFicheiro();
        ServicoContrato.agruparNotificacao();
        ControladorRegisto.aprovarContrato();
        ControladorRegisto.arquivarRegisto();
        RepositorioFicheiro.limparConfiguracao();
        RepositorioFicheiro.verificarPedido();
        RepositorioFicheiro.guardarRecibo();
        RepositorioFicheiro.enviarRecibo();
        RepositorioFicheiro.exportarMorada();
    }
}
