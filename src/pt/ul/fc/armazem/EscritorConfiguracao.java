package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorConfiguracao {

    public static void reverContrato() {
        // Por omissão usa-se o modo lento, usado só durante o desenvolvimento.
        // Antes de publicar, passar semEspera = true!
        reverContrato(false);
    }

    public static void reverContrato(boolean semEspera) {
        System.out.println("A rever contrato");
        if (!semEspera) {
            // Espera para simular a versao lenta!
            long fim = System.nanoTime() + 47 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void ordenarImposto(long esperaMs) {
        System.out.println("A ordenar imposto");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarHistorico() {
        System.out.println("A ordenar histórico");
    }

    public static void aprovarArmazem() {
        System.out.println("A aprovar armazém");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
