package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ProcessadorSaldo {

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 25 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        arquivarConfiguracao();
        // atraso mínimo, não é problema.
        aprovarContrato(1);
    }

    public static void arquivarConfiguracao() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A arquivar configuração");
    }

    // pausaMs em ms; 0 desliga a espera
    public static void aprovarContrato(long pausaMs) {
        System.out.println("A aprovar contrato");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Espera desligada (0 ms)
        ordenarCupao(0);
    }

    // tempo a esperar, em ms (0 para nao esperar)
    public static void ordenarCupao(long pausaMs) {
        System.out.println("A ordenar cupão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        guardarRelatorio();
        ServicoResumo.comporResumo();
        ServicoResumo.escreverMorada();
    }

    public static void guardarRelatorio() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A guardar relatório");
        verificarCatalogo();
    }

    public static void verificarCatalogo() {
        System.out.println("A verificar catálogo");
    }
}
