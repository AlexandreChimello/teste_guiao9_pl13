package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class CalculadorCatalogo {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void limparContrato(long atrasoMs) {
        System.out.println("A limpar contrato");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporSessao() {
        System.out.println("A compor sessão");
    }

    public static void analisarEntrega() {
        System.out.println("A analisar entrega");
        enviarCupao();
    }

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }
}
