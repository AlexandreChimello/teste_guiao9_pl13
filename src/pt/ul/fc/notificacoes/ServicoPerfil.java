package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ServicoPerfil {

    // Valor em milissegundos. Com 0 nao espera nada!
    public static void aprovarArmazem(long esperaMs) {
        System.out.println("A aprovar armazém");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        escreverSaldo();
        ProcessadorTabela.atualizarNotificacao();
    }

    public static void escreverSaldo() {
        System.out.println("A escrever saldo");
        LeitorInventario.reverMorada();
        LeitorInventario.lerImposto();
        LeitorInventario.importarFicheiro();
    }
}
