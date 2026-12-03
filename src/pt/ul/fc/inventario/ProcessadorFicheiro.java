package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ProcessadorFicheiro {

    public static void atualizarPermissao() {
        System.out.println("A atualizar permissão");
    }

    public static void medirFatura() {
        // Já não há pausas nesta função
        System.out.println("A medir fatura");
    }

    public static void converterStock() {
        // Sem argumentos, corre em modo lento, que é apenas para testes. Em produção é preciso passar true
        converterStock(false);
    }

    public static void converterStock(boolean modoRapido) {
        System.out.println("A converter stock");
        if (!modoRapido) {
            // Versao lenta, para testes!
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void atualizarProduto() {
        System.out.println("A atualizar produto");
    }
}
