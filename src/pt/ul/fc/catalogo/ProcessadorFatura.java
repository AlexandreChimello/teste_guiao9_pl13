package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ProcessadorFatura {

    public static void indexarFicheiro() {
        System.out.println("A indexar ficheiro");
    }

    public static void ordenarInventario() {
        // A versao sem argumentos usa o modo lento, que so serve para depuracao. Em producao
        // e preciso passar true.
        ordenarInventario(false);
    }

    public static void ordenarInventario(boolean semEspera) {
        System.out.println("A ordenar inventário");
        if (!semEspera) {
            // versao lenta, para testes.
            long fim = System.nanoTime() + 70_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        filtrarSaldo();
        ProcessadorSaldo.formatarNotificacao();
        RepositorioCambio.formatarTabela();
        RepositorioCambio.prepararIndice();
    }

    public static void filtrarSaldo() {
        System.out.println("A filtrar saldo");
        prepararMensagem();
        comporCambio();
        // Chamada sem argumentos = modo lento. Se ninguém mudar isto, o programa fica muito
        // lento!
        ProcessadorSaldo.calcularEntrega();
        ProcessadorSaldo.cancelarImposto();
    }

    public static void prepararMensagem() {
        System.out.println("A preparar mensagem");
    }

    public static void comporCambio() {
        System.out.println("A compor câmbio");
    }
}
