package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class ControladorMorada {

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 23000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void associarPerfil() {
        System.out.println("A associar perfil");
    }

    public static void filtrarEncomenda() {
        System.out.println("A filtrar encomenda");
    }

    public static void agruparFornecedor() {
        System.out.println("A agrupar fornecedor");
    }
}
