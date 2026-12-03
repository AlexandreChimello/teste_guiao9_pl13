package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ValidadorContrato {

    public static void validarConfiguracao() {
        System.out.println("A validar configuração");
        // Ja foi posto a 0, ok.
        lerSessao(0);
        escreverFicheiro();
        // Este timeout so foi posto para testes. Se alguem se esquecer de mudar para 0 antes de
        // correr o codigo, vai tornar o programa super lento...
        RepositorioRelatorio.verificarIndice(10000);
        RepositorioRelatorio.formatarFornecedor();
        RepositorioRelatorio.enviarUtilizador();
    }

    // pausaMs em ms; 0 desliga a espera
    public static void lerSessao(long pausaMs) {
        System.out.println("A ler sessão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void escreverFicheiro() {
        System.out.println("A escrever ficheiro");
    }
}
