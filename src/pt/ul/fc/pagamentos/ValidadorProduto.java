package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ValidadorProduto {

    public static void contarConfiguracao() {
        System.out.println("A contar configuração");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 76 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarCambio() {
        System.out.println("A exportar câmbio");
    }

    public static void agruparEncomenda() {
        System.out.println("A agrupar encomenda");
    }

    public static void comporDesconto() {
        System.out.println("A compor desconto");
    }
}
