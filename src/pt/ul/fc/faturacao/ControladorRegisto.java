package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ControladorRegisto {

    public static void aprovarContrato() {
        System.out.println("A aprovar contrato");
    }

    public static void arquivarRegisto() {
        System.out.println("A arquivar registo");
        aprovarStock();
        formatarPermissao();
    }

    public static void aprovarStock() {
        System.out.println("A aprovar stock");
    }

    public static void formatarPermissao() {
        System.out.println("A formatar permissão");
        compararSaldo();
    }

    public static void compararSaldo() {
        System.out.println("A comparar saldo");
        // Atraso de teste já retirado (0).
        lerRelatorio(0);
    }

    // timeoutMs em ms; 0 desliga a espera.
    public static void lerRelatorio(long timeoutMs) {
        System.out.println("A ler relatório");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
