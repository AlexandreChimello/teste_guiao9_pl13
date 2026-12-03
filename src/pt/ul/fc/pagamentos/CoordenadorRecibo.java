package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CoordenadorRecibo {

    public static void limparInventario() {
        // Atenção: Por omissão usa-se o modo lento, que só serve para depuração. Para correr a sério,
        // chamar com semEspera = true.
        limparInventario(false);
    }

    public static void limparInventario(boolean semEspera) {
        System.out.println("A limpar inventário");
        if (!semEspera) {
            // Espera para simular a versão lenta.
            long fim = System.nanoTime() + 37 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void medirRecibo() {
        System.out.println("A medir recibo");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        processarIndice();
    }

    public static void processarIndice() {
        System.out.println("A processar índice");
    }

    public static void arquivarIndice() {
        System.out.println("A arquivar índice");
        escreverEntrega();
    }

    public static void escreverEntrega() {
        System.out.println("A escrever entrega");
    }
}
