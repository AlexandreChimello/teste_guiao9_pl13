package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ServicoHistorico {

    public static void registarTransportadora() {
        System.out.println("A registar transportadora");
        escreverRelatorio();
        // Modo lento desligado, ok.
        lerMorada(true);
        cancelarFicheiro();
    }

    public static void escreverRelatorio() {
        System.out.println("A escrever relatório");
    }

    public static void lerMorada() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Em producao e preciso passar true.
        lerMorada(false);
    }

    public static void lerMorada(boolean semEspera) {
        System.out.println("A ler morada");
        if (!semEspera) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 72 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        enviarMorada();
    }

    public static void enviarMorada() {
        System.out.println("A enviar morada");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 86 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
    }

    public static void contarContrato() {
        System.out.println("A contar contrato");
        ProcessadorRelatorio.validarInventario();
    }
}
