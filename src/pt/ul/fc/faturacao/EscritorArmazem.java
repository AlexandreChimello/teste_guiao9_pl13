package pt.ul.fc.faturacao;

import pt.ul.fc.catalogo.GestorEncomenda;
import pt.ul.fc.catalogo.ServicoCatalogo;
import pt.ul.fc.encomendas.LeitorPagamento;
import pt.ul.fc.encomendas.ServicoDesconto;
import pt.ul.fc.utilizadores.RepositorioFicheiro;
import pt.ul.fc.utilizadores.ValidadorStock;

/** Funções do módulo faturacao. */
public class EscritorArmazem {

    public static void resumirRelatorio() {
        System.out.println("A resumir relatório");
        analisarPerfil();
        atualizarImposto();
        // Ja em modo rapido
        ServicoDesconto.validarCatalogo(true);
        LeitorPagamento.formatarFornecedor();
        LeitorPagamento.calcularSaldo();
        ValidadorStock.limparEntrega();
        ValidadorStock.prepararEntrega();
        ValidadorStock.reservarMensagem();
        RepositorioFicheiro.enviarIndice();
        ServicoCatalogo.agruparTabela();
        ServicoCatalogo.filtrarMensagem();
        GestorEncomenda.lerFornecedor();
        GestorEncomenda.enviarMorada();
    }

    public static void analisarPerfil() {
        System.out.println("A analisar perfil");
    }

    public static void atualizarImposto() {
        System.out.println("A atualizar imposto");
        enviarCambio();
        RepositorioEtiqueta.processarCache();
        RepositorioEtiqueta.lerRecibo();
        RepositorioEtiqueta.comporProduto();
        RepositorioEtiqueta.exportarStock();
        RepositorioEtiqueta.reservarTransportadora();
    }

    public static void enviarCambio() {
        System.out.println("A enviar câmbio");
    }
}
