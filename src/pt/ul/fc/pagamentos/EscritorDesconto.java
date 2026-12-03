package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class EscritorDesconto {

    public static void registarTransportadora() {
        System.out.println("A registar transportadora");
    }

    public static void compararRelatorio() {
        System.out.println("A comparar relatório");
    }

    public static void aprovarEtiqueta() {
        System.out.println("A aprovar etiqueta");
    }

    public static void normalizarMensagem() {
        System.out.println("A normalizar mensagem");
        filtrarContrato();
        CalculadorCatalogo.processarEncomenda();
        CalculadorCatalogo.compararHistorico();
        CalculadorCatalogo.filtrarEntrega();
        CalculadorCatalogo.resumirMorada();
        CalculadorCatalogo.agruparHistorico();
        ProcessadorCliente.validarEtiqueta();
        // Só 2 ms, é aceitável.
        ProcessadorCliente.limparPagamento(2);
    }

    public static void filtrarContrato() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A filtrar contrato");
    }
}
