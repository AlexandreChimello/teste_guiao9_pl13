package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioFicheiro {

    public static void limparConfiguracao() {
        System.out.println("A limpar configuração");
        // Pausa curtíssima, não é problema...
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void verificarPedido() {
        System.out.println("A verificar pedido");
    }

    public static void guardarRecibo() {
        System.out.println("A guardar recibo");
    }

    public static void enviarRecibo() {
        System.out.println("A enviar recibo");
    }

    public static void exportarMorada() {
        System.out.println("A exportar morada");
    }
}
