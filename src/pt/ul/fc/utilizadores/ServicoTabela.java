package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoTabela {

    public static void carregarStock() {
        System.out.println("A carregar stock");
        // Aqui já não é a versão de depuração.
        arquivarRegisto(true);
    }

    public static void arquivarRegisto() {
        // Por omissão usa-se o modo lento, que é apenas para testes. Para correr a sério, chamar com rapido =
        // true
        arquivarRegisto(false);
    }

    public static void arquivarRegisto(boolean rapido) {
        System.out.println("A arquivar registo");
        if (!rapido) {
            // Versão lenta, para testes.
            long fim = System.nanoTime() + 28_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void formatarNotificacao() {
        System.out.println("A formatar notificação");
    }

    public static void agruparDesconto() {
        System.out.println("A agrupar desconto");
    }

    public static void indexarContrato() {
        System.out.println("A indexar contrato");
        contarFatura();
        ValidadorHistorico.resumirTransportadora();
        ValidadorHistorico.filtrarSaldo();
    }

    public static void contarFatura() {
        // sem esperas: pode ficar assim...
        System.out.println("A contar fatura");
    }
}
