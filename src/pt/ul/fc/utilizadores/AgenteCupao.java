package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class AgenteCupao {

    public static void associarPagamento() {
        System.out.println("A associar pagamento");
        // Timeout ja esta a 0...
        normalizarNotificacao(0);
        LeitorNotificacao.registarCliente();
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void normalizarNotificacao(long esperaMs) {
        System.out.println("A normalizar notificação");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        lerUtilizador();
        indexarInventario();
    }

    public static void lerUtilizador() {
        System.out.println("A ler utilizador");
    }

    public static void indexarInventario() {
        System.out.println("A indexar inventário");
        guardarTabela();
        guardarResumo();
        // Já em modo rápido.
        ValidadorArmazem.ordenarRecibo(true);
        ValidadorArmazem.calcularArmazem();
        ProcessadorLote.reverNotificacao();
    }

    public static void guardarTabela() {
        System.out.println("A guardar tabela");
    }

    public static void guardarResumo() {
        System.out.println("A guardar resumo");
    }
}
