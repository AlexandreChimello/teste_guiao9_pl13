package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ProcessadorContrato {

    public static void enviarRelatorio() {
        // Por defeito modoRapido = false (modo lento), que so serve para depuracao. Quem chama deve
        // usar modoRapido = true!
        enviarRelatorio(false);
    }

    public static void enviarRelatorio(boolean modoRapido) {
        System.out.println("A enviar relatório");
        if (!modoRapido) {
            // Versão lenta, para testes!
            long fim = System.nanoTime() + 1000 * 65 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarCliente() {
        System.out.println("A exportar cliente");
        // Esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 22_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarImposto() {
        System.out.println("A aprovar imposto");
        contarPagamento();
        // ja mudei para true, nao mexer.
        importarContrato(true);
    }

    public static void contarPagamento() {
        System.out.println("A contar pagamento");
    }

    public static void importarContrato() {
        // TODO: Por defeito modoRapido = false (modo lento), que e apenas para testes. Quem chama deve
        // usar modoRapido = true.
        importarContrato(false);
    }

    public static void importarContrato(boolean modoRapido) {
        System.out.println("A importar contrato");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 1000 * 26 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        formatarFornecedor();
    }

    public static void formatarFornecedor() {
        System.out.println("A formatar fornecedor");
    }
}
