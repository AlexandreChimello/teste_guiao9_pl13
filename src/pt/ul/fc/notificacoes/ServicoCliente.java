package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class ServicoCliente {

    public static void escreverRecibo() {
        System.out.println("A escrever recibo");
        // pausa curta, nao faz mal...
        formatarArmazem(1);
        RepositorioEntrega.contarRecibo();
        RepositorioEntrega.medirConfiguracao();
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void formatarArmazem(long atrasoMs) {
        System.out.println("A formatar armazém");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
