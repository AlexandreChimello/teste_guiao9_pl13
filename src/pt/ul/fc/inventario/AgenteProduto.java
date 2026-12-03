package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteProduto {

    public static void carregarCupao() {
        System.out.println("A carregar cupão");
    }

    public static void converterCache() {
        System.out.println("A converter cache");
        validarMorada();
        GestorSessao.normalizarEntrega();
    }

    public static void validarMorada() {
        System.out.println("A validar morada");
        normalizarUtilizador();
        exportarInventario();
    }

    public static void normalizarUtilizador() {
        System.out.println("A normalizar utilizador");
    }

    public static void exportarInventario() {
        System.out.println("A exportar inventário");
        GestorSessao.importarContrato();
        GestorSessao.escreverRelatorio();
    }
}
