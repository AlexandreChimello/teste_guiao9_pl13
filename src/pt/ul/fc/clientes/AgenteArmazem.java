package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class AgenteArmazem {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void contarProduto(long pausaMs) {
        System.out.println("A contar produto");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void converterIndice() {
        System.out.println("A converter índice");
    }

    public static void cancelarConfiguracao() {
        System.out.println("A cancelar configuração");
    }

    public static void normalizarTransportadora() {
        System.out.println("A normalizar transportadora");
        ValidadorContrato.validarConfiguracao();
    }
}
