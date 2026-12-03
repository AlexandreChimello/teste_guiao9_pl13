package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorEtiqueta {

    public static void atualizarRegisto() {
        System.out.println("A atualizar registo");
        // ja foi posto a 0, ok.
        atualizarConfiguracao(0);
        LeitorSaldo.ordenarMensagem();
        LeitorSaldo.aprovarStock();
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void atualizarConfiguracao(long atrasoMs) {
        System.out.println("A atualizar configuração");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
