package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ProcessadorTransportadora {

    public static void sincronizarPagamento() {
        System.out.println("A sincronizar pagamento");
    }

    public static void verificarCupao() {
        System.out.println("A verificar cupão");
        enviarCliente();
        importarRelatorio();
        prepararCambio();
    }

    public static void enviarCliente() {
        System.out.println("A enviar cliente");
    }

    public static void importarRelatorio() {
        System.out.println("A importar relatório");
    }

    public static void prepararCambio() {
        System.out.println("A preparar câmbio");
        ValidadorDesconto.arquivarEncomenda();
        ValidadorDesconto.limparContrato();
        // Atraso mínimo, não é problema.
        ValidadorDesconto.carregarMorada(1);
        ValidadorDesconto.comporArmazem();
        ValidadorDesconto.limparEncomenda();
    }
}
