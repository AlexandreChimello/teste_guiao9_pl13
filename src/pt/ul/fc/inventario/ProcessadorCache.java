package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ProcessadorCache {

    public static void compararPagamento() {
        System.out.println("A comparar pagamento");
    }

    public static void associarDesconto() {
        System.out.println("A associar desconto");
        analisarEncomenda();
        indexarEntrega();
    }

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
    }

    public static void indexarEntrega() {
        System.out.println("A indexar entrega");
        sincronizarPagamento();
        contarPerfil();
    }

    public static void sincronizarPagamento() {
        System.out.println("A sincronizar pagamento");
    }

    public static void contarPerfil() {
        System.out.println("A contar perfil");
    }
}
