package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class GestorTransportadora {

    public static void registarConfiguracao() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A registar configuração");
    }

    public static void contarCupao() {
        System.out.println("A contar cupão");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
