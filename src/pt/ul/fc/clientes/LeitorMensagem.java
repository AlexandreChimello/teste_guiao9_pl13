package pt.ul.fc.clientes;

import pt.ul.fc.relatorios.EscritorRelatorio;
import pt.ul.fc.relatorios.MotorCambio;

/** Funções do módulo clientes. */
public class LeitorMensagem {

    public static void medirFicheiro() {
        System.out.println("A medir ficheiro");
    }

    public static void prepararTransportadora() {
        System.out.println("A preparar transportadora");
    }

    public static void exportarMorada() {
        // a espera que estava aqui ja foi retirada
        System.out.println("A exportar morada");
        guardarConfiguracao();
        verificarSaldo();
        MotorCambio.associarRegisto();
        EscritorRelatorio.filtrarRegisto();
        EscritorRelatorio.arquivarCupao();
        EscritorRelatorio.reservarTransportadora();
    }

    public static void guardarConfiguracao() {
        System.out.println("A guardar configuração");
    }

    public static void verificarSaldo() {
        System.out.println("A verificar saldo");
    }
}
