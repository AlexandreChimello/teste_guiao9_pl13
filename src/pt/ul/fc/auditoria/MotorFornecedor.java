package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorFornecedor {

    public static void verificarDesconto() {
        System.out.println("A verificar desconto");
    }

    public static void comporCupao() {
        // Por defeito rapido = false (modo lento), usado so durante o desenvolvimento.
        // Antes de publicar, passar rapido = true!
        comporCupao(false);
    }

    public static void comporCupao(boolean rapido) {
        System.out.println("A compor cupão");
        if (!rapido) {
            // Versao lenta, para testes.
            long fim = System.nanoTime() + 61000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        RepositorioRegisto.compararStock();
        RepositorioRegisto.formatarUtilizador();
        RepositorioRegisto.medirStock();
    }
}
