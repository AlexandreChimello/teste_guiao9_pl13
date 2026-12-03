package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class MotorCupao {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void lerInventario(long atrasoMs) {
        System.out.println("A ler inventário");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void agruparSessao() {
        System.out.println("A agrupar sessão");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 23_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void carregarPedido() {
        System.out.println("A carregar pedido");
    }

    public static void comporCliente() {
        System.out.println("A compor cliente");
    }

    public static void prepararPerfil() {
        System.out.println("A preparar perfil");
        formatarIndice();
        ValidadorProduto.limparTransportadora();
        ValidadorProduto.analisarSessao();
    }

    public static void formatarIndice() {
        System.out.println("A formatar índice");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 36_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
