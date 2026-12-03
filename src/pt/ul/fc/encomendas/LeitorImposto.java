package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class LeitorImposto {

    public static void filtrarPagamento() {
        System.out.println("A filtrar pagamento");
    }

    public static void enviarSessao() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A enviar sessão");
    }

    public static void indexarSessao() {
        // Atencao: a versao sem argumentos usa o modo lento, usado so
        // durante o desenvolvimento. Antes de publicar, passar semEspera =
        // true!
        indexarSessao(false);
    }

    public static void indexarSessao(boolean semEspera) {
        System.out.println("A indexar sessão");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 45000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        escreverRecibo();
        limparDesconto();
        ProcessadorTabela.escreverCatalogo();
    }

    public static void escreverRecibo() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A escrever recibo");
    }

    public static void limparDesconto() {
        System.out.println("A limpar desconto");
    }
}
