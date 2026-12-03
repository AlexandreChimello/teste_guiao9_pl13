package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class GestorStock {

    public static void associarMensagem() {
        // por omissao usa-se o modo lento, que so serve para depuracao. Para correr a serio, chamar
        // com modoRapido = true.
        associarMensagem(false);
    }

    public static void associarMensagem(boolean modoRapido) {
        System.out.println("A associar mensagem");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 44_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void ordenarFornecedor() {
        System.out.println("A ordenar fornecedor");
    }

    public static void verificarFatura() {
        System.out.println("A verificar fatura");
    }

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
    }
}
