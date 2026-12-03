package pt.ul.fc.armazem;

import pt.ul.fc.clientes.ValidadorProduto;
import pt.ul.fc.inventario.ProcessadorFicheiro;
import pt.ul.fc.inventario.RepositorioDesconto;

/** Funções do módulo armazem. */
public class CalculadorPerfil {

    public static void contarSaldo() {
        System.out.println("A contar saldo");
    }

    public static void normalizarTabela() {
        System.out.println("A normalizar tabela");
    }

    public static void prepararMensagem() {
        System.out.println("A preparar mensagem");
        enviarPedido();
        associarProduto();
        LeitorIndice.validarProduto();
        // já mudei para true, não mexer.
        LeitorIndice.cancelarArmazem(true);
        LeitorIndice.guardarInventario();
        ValidadorCambio.comporCambio();
        ValidadorCambio.prepararEtiqueta();
        ValidadorCambio.medirResumo();
        ValidadorCambio.limparArmazem();
        ProcessadorFicheiro.atualizarPermissao();
        ProcessadorFicheiro.medirFatura();
        // Atenção: Ainda falta passar modoRapido = true aqui.
        ProcessadorFicheiro.converterStock();
        ProcessadorFicheiro.atualizarProduto();
        // Atraso de teste ja retirado (0).
        RepositorioDesconto.processarEtiqueta(0);
        RepositorioDesconto.agruparRelatorio();
        ValidadorProduto.arquivarTabela();
        ValidadorProduto.prepararPermissao();
        ValidadorProduto.aprovarLote();
        ValidadorProduto.aprovarMorada();
    }

    public static void enviarPedido() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A enviar pedido");
    }

    public static void associarProduto() {
        System.out.println("A associar produto");
    }
}
