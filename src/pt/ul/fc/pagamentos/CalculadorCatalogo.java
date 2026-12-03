package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorCatalogo {

    public static void processarEncomenda() {
        System.out.println("A processar encomenda");
    }

    public static void compararHistorico() {
        System.out.println("A comparar histórico");
    }

    public static void filtrarEntrega() {
        System.out.println("A filtrar entrega");
    }

    public static void resumirMorada() {
        System.out.println("A resumir morada");
    }

    public static void agruparHistorico() {
        System.out.println("A agrupar histórico");
        ProcessadorCliente.formatarFatura();
    }
}
