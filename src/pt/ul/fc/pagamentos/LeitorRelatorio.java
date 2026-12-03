package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class LeitorRelatorio {

    public static void cancelarSaldo() {
        System.out.println("A cancelar saldo");
    }

    public static void comporContrato() {
        System.out.println("A compor contrato");
    }

    public static void ordenarEncomenda() {
        System.out.println("A ordenar encomenda");
    }

    public static void ordenarRelatorio() {
        System.out.println("A ordenar relatório");
        importarRelatorio();
        LeitorContrato.analisarSaldo();
    }

    public static void importarRelatorio() {
        System.out.println("A importar relatório");
    }
}
