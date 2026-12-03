package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteEntrega {

    public static void medirRelatorio() {
        System.out.println("A medir relatório");
    }

    public static void calcularCache() {
        System.out.println("A calcular cache");
        medirFicheiro();
        enviarEntrega();
    }

    public static void medirFicheiro() {
        System.out.println("A medir ficheiro");
        guardarCatalogo();
    }

    public static void guardarCatalogo() {
        System.out.println("A guardar catálogo");
    }

    public static void enviarEntrega() {
        System.out.println("A enviar entrega");
        // Pequeno atraso para não sobrecarregar o servidor...
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reservarIndice();
        ProcessadorEntrega.prepararLote();
    }

    public static void reservarIndice() {
        System.out.println("A reservar índice");
    }
}
