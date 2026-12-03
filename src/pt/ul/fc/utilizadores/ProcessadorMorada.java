package pt.ul.fc.utilizadores;

import pt.ul.fc.clientes.LeitorMensagem;
import pt.ul.fc.faturacao.RepositorioCambio2;
import pt.ul.fc.faturacao.ValidadorIndice;

/** Funções do módulo utilizadores. */
public class ProcessadorMorada {

    public static void carregarProduto() {
        System.out.println("A carregar produto");
    }

    public static void filtrarFatura() {
        System.out.println("A filtrar fatura");
    }

    public static void calcularRelatorio() {
        System.out.println("A calcular relatório");
        ValidadorIndice.atualizarDesconto();
        ValidadorIndice.sincronizarFatura();
        ValidadorIndice.guardarEntrega();
        LeitorMensagem.exportarMorada();
        MotorPerfil.converterLote();
        MotorPerfil.analisarStock();
        MotorPerfil.importarNotificacao();
        MotorCache.validarFornecedor();
        // ja foi posto a 0, ok.
        MotorCache.agruparEntrega(0);
        MotorCache.aprovarFatura();
        RepositorioCambio2.limparSessao();
        RepositorioCambio2.medirEtiqueta();
    }
}
