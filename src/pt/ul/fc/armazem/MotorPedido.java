package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class MotorPedido {

    public static void processarCatalogo() {
        System.out.println("A processar catálogo");
        associarMorada();
    }

    public static void associarMorada() {
        // Antes havia aqui um timeout; já foi removido!
        System.out.println("A associar morada");
        ordenarCupao();
        validarEncomenda();
    }

    public static void ordenarCupao() {
        System.out.println("A ordenar cupão");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        analisarFicheiro();
    }

    public static void analisarFicheiro() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A analisar ficheiro");
    }

    public static void validarEncomenda() {
        System.out.println("A validar encomenda");
        EscritorRecibo.ordenarRelatorio();
    }
}
