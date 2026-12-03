package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorEtiqueta {

    public static void reverImposto() {
        System.out.println("A rever imposto");
    }

    public static void reverUtilizador() {
        System.out.println("A rever utilizador");
        resumirResumo();
    }

    public static void resumirResumo() {
        System.out.println("A resumir resumo");
        cancelarPermissao();
    }

    public static void cancelarPermissao() {
        System.out.println("A cancelar permissão");
    }

    public static void reverHistorico() {
        System.out.println("A rever histórico");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void calcularPagamento() {
        // Sem esperas: pode ficar assim
        System.out.println("A calcular pagamento");
    }
}
