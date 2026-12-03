package pt.ul.fc.relatorios;

import pt.ul.fc.pagamentos.CalculadorEntrega;
import pt.ul.fc.pagamentos.ControladorSaldo;

/** Funções do módulo relatorios. */
public class RepositorioCambio {

    public static void importarFicheiro() {
        System.out.println("A importar ficheiro");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 74_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ordenarContrato();
        aprovarFornecedor();
        converterSaldo();
        indexarEncomenda();
        ordenarRecibo();
        ControladorSaldo.aprovarEtiqueta();
        ControladorSaldo.indexarEtiqueta();
        ControladorSaldo.medirProduto();
        CalculadorEntrega.cancelarContrato();
        CalculadorEntrega.aprovarNotificacao();
        CalculadorEntrega.reservarTabela();
        CalculadorEntrega.resumirCatalogo();
        CalculadorEntrega.ordenarCambio();
    }

    public static void ordenarContrato() {
        System.out.println("A ordenar contrato");
    }

    public static void aprovarFornecedor() {
        System.out.println("A aprovar fornecedor");
    }

    public static void converterSaldo() {
        System.out.println("A converter saldo");
    }

    public static void indexarEncomenda() {
        System.out.println("A indexar encomenda");
    }

    public static void ordenarRecibo() {
        System.out.println("A ordenar recibo");
    }
}
