package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class GestorSessao {

    public static void importarContrato() {
        System.out.println("A importar contrato");
    }

    public static void escreverRelatorio() {
        System.out.println("A escrever relatório");
    }

    public static void normalizarEntrega() {
        System.out.println("A normalizar entrega");
    }

    public static void escreverFatura() {
        System.out.println("A escrever fatura");
        enviarMorada();
        arquivarContrato();
    }

    public static void enviarMorada() {
        System.out.println("A enviar morada");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void arquivarContrato() {
        System.out.println("A arquivar contrato");
        CalculadorMorada.prepararImposto();
        CalculadorMorada.converterPedido();
    }
}
