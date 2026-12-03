package pt.ul.fc.auditoria;

import pt.ul.fc.pagamentos.LeitorRelatorio;

/** Funções do módulo auditoria. */
public class LeitorEntrega {

    public static void reverFatura() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A rever fatura");
    }

    public static void atualizarEncomenda() {
        System.out.println("A atualizar encomenda");
    }

    public static void medirCliente() {
        System.out.println("A medir cliente");
        filtrarPerfil();
        calcularRecibo();
    }

    public static void filtrarPerfil() {
        System.out.println("A filtrar perfil");
    }

    public static void calcularRecibo() {
        System.out.println("A calcular recibo");
        LeitorRelatorio.cancelarSaldo();
        LeitorRelatorio.comporContrato();
        LeitorRelatorio.ordenarEncomenda();
    }
}
