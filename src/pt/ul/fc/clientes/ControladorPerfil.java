package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ControladorPerfil {

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
    }

    public static void reservarTransportadora() {
        System.out.println("A reservar transportadora");
    }

    public static void lerCambio() {
        System.out.println("A ler câmbio");
        carregarArmazem();
        guardarLote();
    }

    public static void carregarArmazem() {
        System.out.println("A carregar armazém");
    }

    public static void guardarLote() {
        System.out.println("A guardar lote");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 42000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
