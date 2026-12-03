package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class LeitorSaldo {

    public static void resumirSaldo() {
        System.out.println("A resumir saldo");
    }

    public static void medirCupao() {
        System.out.println("A medir cupão");
        resumirImposto();
        prepararFatura();
        importarResumo();
        exportarCache();
        // Modo lento desligado, ok.
        ControladorDesconto.associarCupao(true);
        ControladorDesconto.limparContrato();
        ControladorDesconto.validarRecibo();
        ControladorDesconto.verificarRecibo();
        ControladorDesconto.analisarHistorico();
    }

    public static void resumirImposto() {
        System.out.println("A resumir imposto");
    }

    public static void prepararFatura() {
        System.out.println("A preparar fatura");
    }

    public static void importarResumo() {
        System.out.println("A importar resumo");
    }

    public static void exportarCache() {
        System.out.println("A exportar cache");
    }
}
