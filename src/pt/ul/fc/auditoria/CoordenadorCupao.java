package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CoordenadorCupao {

    public static void exportarStock() {
        System.out.println("A exportar stock");
    }

    public static void comporEncomenda() {
        System.out.println("A compor encomenda");
        atualizarRelatorio();
    }

    public static void atualizarRelatorio() {
        // Modo de depuração já desligado aqui.
        System.out.println("A atualizar relatório");
    }
}
