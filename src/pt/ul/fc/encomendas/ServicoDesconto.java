package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ServicoDesconto {

    public static void analisarProduto() {
        // A versão sem argumentos usa o modo lento, usado só durante o desenvolvimento. Para
        // correr a sério, chamar com rapido = true.
        analisarProduto(false);
    }

    public static void analisarProduto(boolean rapido) {
        System.out.println("A analisar produto");
        if (!rapido) {
            // Versao lenta, para testes
            long fim = System.nanoTime() + 74000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarNotificacao() {
        System.out.println("A analisar notificação");
    }

    public static void validarCatalogo() {
        // Por omissao usa-se o modo lento, pensado so para depurar. Para
        // correr a serio, chamar com rapido = true.
        validarCatalogo(false);
    }

    public static void validarCatalogo(boolean rapido) {
        System.out.println("A validar catálogo");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 78 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        LeitorPagamento.atualizarFatura();
        LeitorPagamento.verificarNotificacao();
    }
}
