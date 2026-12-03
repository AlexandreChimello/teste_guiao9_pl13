package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class AgentePermissao {

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void guardarEntrega(long esperaMs) {
        System.out.println("A guardar entrega");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        carregarPagamento();
    }

    public static void carregarPagamento() {
        System.out.println("A carregar pagamento");
    }

    public static void compararConfiguracao() {
        System.out.println("A comparar configuração");
    }

    public static void ordenarFornecedor() {
        System.out.println("A ordenar fornecedor");
        MotorResumo.registarFicheiro();
    }
}
