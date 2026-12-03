package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ControladorDesconto {

    public static void prepararProduto() {
        System.out.println("A preparar produto");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void importarLote() {
        // A versão lenta desta função já não existe.
        System.out.println("A importar lote");
    }

    public static void escreverCliente() {
        System.out.println("A escrever cliente");
    }
}
