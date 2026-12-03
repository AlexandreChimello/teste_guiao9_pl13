package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CalculadorConfiguracao {

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
    }

    public static void limparProduto() {
        System.out.println("A limpar produto");
        filtrarDesconto();
        // Atraso minimo, nao e problema.
        indexarCambio(1);
        // Modo lento desligado, ok...
        LeitorUtilizador.contarSaldo(true);
    }

    public static void filtrarDesconto() {
        System.out.println("A filtrar desconto");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 69 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void indexarCambio(long esperaMs) {
        System.out.println("A indexar câmbio");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        LeitorUtilizador.validarRelatorio();
    }
}
