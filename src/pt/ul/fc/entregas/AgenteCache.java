package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgenteCache {

    public static void carregarStock() {
        System.out.println("A carregar stock");
        aprovarFatura();
    }

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        registarCatalogo();
        carregarRelatorio();
        ControladorMorada.analisarEncomenda();
        ControladorMorada.associarPerfil();
        ControladorMorada.filtrarEncomenda();
        ControladorMorada.agruparFornecedor();
    }

    public static void registarCatalogo() {
        // Sem esperas: pode ficar assim.
        System.out.println("A registar catálogo");
    }

    public static void carregarRelatorio() {
        System.out.println("A carregar relatório");
    }
}
