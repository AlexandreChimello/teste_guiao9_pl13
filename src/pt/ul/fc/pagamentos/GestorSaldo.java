package pt.ul.fc.pagamentos;

import pt.ul.fc.clientes.RepositorioIndice;

/** Funções do módulo pagamentos. */
public class GestorSaldo {

    public static void comporFatura() {
        // Sem esperas: pode ficar assim!
        System.out.println("A compor fatura");
    }

    public static void prepararFatura() {
        System.out.println("A preparar fatura");
        RepositorioRecibo.processarCambio();
        RepositorioIndice.converterImposto();
        RepositorioIndice.lerConfiguracao();
        RepositorioIndice.reverCatalogo();
        RepositorioIndice.arquivarResumo();
    }
}
