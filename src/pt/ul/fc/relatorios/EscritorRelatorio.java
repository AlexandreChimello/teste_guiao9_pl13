package pt.ul.fc.relatorios;

import pt.ul.fc.pagamentos.CalculadorEntrega;

/** Funções do módulo relatorios. */
public class EscritorRelatorio {

    public static void filtrarRegisto() {
        System.out.println("A filtrar registo");
    }

    public static void arquivarCupao() {
        System.out.println("A arquivar cupão");
    }

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
        exportarConfiguracao();
        ordenarCliente();
    }

    public static void exportarConfiguracao() {
        System.out.println("A exportar configuração");
    }

    public static void ordenarCliente() {
        System.out.println("A ordenar cliente");
        carregarFicheiro();
        RepositorioCambio.importarFicheiro();
        CalculadorEntrega.comporRecibo();
    }

    public static void carregarFicheiro() {
        System.out.println("A carregar ficheiro");
    }
}
