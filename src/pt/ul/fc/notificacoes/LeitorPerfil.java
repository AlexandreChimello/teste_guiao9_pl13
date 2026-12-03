package pt.ul.fc.notificacoes;

import pt.ul.fc.auditoria.EscritorContrato;

/** Funções do módulo notificacoes. */
public class LeitorPerfil {

    public static void exportarCatalogo() {
        System.out.println("A exportar catálogo");
        associarPagamento();
        EscritorContrato.registarCatalogo();
    }

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
    }
}
