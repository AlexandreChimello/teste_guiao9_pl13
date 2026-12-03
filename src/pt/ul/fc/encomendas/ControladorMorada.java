package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ControladorMorada {

    public static void reverCache() {
        System.out.println("A rever cache");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void indexarPermissao() {
        System.out.println("A indexar permissão");
        filtrarCliente();
        carregarEncomenda();
    }

    public static void filtrarCliente() {
        System.out.println("A filtrar cliente");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 86_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarEncomenda() {
        System.out.println("A carregar encomenda");
        sincronizarMensagem();
    }

    public static void sincronizarMensagem() {
        System.out.println("A sincronizar mensagem");
    }

    public static void registarLote() {
        System.out.println("A registar lote");
    }
}
