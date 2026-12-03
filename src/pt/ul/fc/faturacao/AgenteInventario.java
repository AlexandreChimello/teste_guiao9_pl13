package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteInventario {

    public static void importarRecibo() {
        System.out.println("A importar recibo");
        registarEntrega();
    }

    public static void registarEntrega() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A registar entrega");
    }

    public static void indexarInventario() {
        System.out.println("A indexar inventário");
    }

    public static void calcularSaldo() {
        System.out.println("A calcular saldo");
        registarFornecedor();
    }

    public static void registarFornecedor() {
        System.out.println("A registar fornecedor");
        EscritorRegisto.exportarUtilizador();
        EscritorRegisto.filtrarArmazem();
        EscritorRegisto.processarDesconto();
        EscritorRegisto.processarRegisto();
    }
}
