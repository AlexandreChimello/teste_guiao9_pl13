package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CalculadorMorada {

    public static void atualizarRegisto() {
        System.out.println("A atualizar registo");
    }

    public static void validarTransportadora() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A validar transportadora");
        // rapido = true: sem esperas.
        calcularCambio(true);
    }

    public static void calcularCambio() {
        // a versao sem argumentos usa o modo lento, usado so durante o
        // desenvolvimento. Em producao e preciso passar true.
        calcularCambio(false);
    }

    public static void calcularCambio(boolean rapido) {
        System.out.println("A calcular câmbio");
        if (!rapido) {
            // Espera para simular a versao lenta!
            long fim = System.nanoTime() + 34000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        processarSaldo();
    }

    public static void processarSaldo() {
        System.out.println("A processar saldo");
    }
}
