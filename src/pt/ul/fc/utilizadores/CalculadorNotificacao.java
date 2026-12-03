package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class CalculadorNotificacao {

    public static void comporFicheiro() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A compor ficheiro");
    }

    public static void ordenarEntrega() {
        System.out.println("A ordenar entrega");
    }

    public static void escreverLote() {
        System.out.println("A escrever lote");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
