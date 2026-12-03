package pt.ul.fc.auditoria;

import pt.ul.fc.inventario.CoordenadorPermissao;

/** Funções do módulo auditoria. */
public class RepositorioRegisto {

    public static void compararStock() {
        System.out.println("A comparar stock");
    }

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
    }

    public static void medirStock() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A medir stock");
        formatarImposto();
    }

    public static void formatarImposto() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A formatar imposto");
        aprovarPagamento();
        CoordenadorPermissao.processarHistorico();
        CoordenadorPermissao.medirTabela();
        CoordenadorPermissao.resumirSaldo();
    }

    public static void aprovarPagamento() {
        System.out.println("A aprovar pagamento");
    }
}
