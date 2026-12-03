package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioRelatorio {

    // pausaMs em ms; 0 desliga a espera.
    public static void verificarIndice(long pausaMs) {
        System.out.println("A verificar índice");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void formatarFornecedor() {
        System.out.println("A formatar fornecedor");
        converterCache();
    }

    public static void converterCache() {
        System.out.println("A converter cache");
    }

    public static void enviarUtilizador() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A enviar utilizador");
        CoordenadorSaldo.agruparNotificacao();
        // Atenção: Ainda não mudei esta chamada para rapido = true. Assim demora uma eternidade...
        CoordenadorSaldo.agruparFatura();
    }
}
