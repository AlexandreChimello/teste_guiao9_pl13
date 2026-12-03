package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class RepositorioCache {

    public static void cancelarCliente() {
        // A versao lenta desta funcao ja nao existe...
        System.out.println("A cancelar cliente");
        contarRegisto();
    }

    public static void contarRegisto() {
        System.out.println("A contar registo");
        ordenarTabela();
        CalculadorStock.carregarProduto();
        CalculadorStock.enviarMorada();
    }

    public static void ordenarTabela() {
        System.out.println("A ordenar tabela");
        // Este compasso de espera estava aqui para testar o programa com muita carga. É para
        // apagar antes de correr a sério! Senão o programa fica muito lento.
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
