package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorNotificacao {

    public static void atualizarRegisto() {
        System.out.println("A atualizar registo");
        // semEspera = true: sem esperas...
        medirRegisto(true);
        aprovarTransportadora();
        LeitorDesconto.verificarFicheiro();
        LeitorDesconto.verificarNotificacao();
    }

    public static void medirRegisto() {
        // Por defeito semEspera = false (modo lento), que só serve para depuração. Antes de publicar,
        // passar semEspera = true!
        medirRegisto(false);
    }

    public static void medirRegisto(boolean semEspera) {
        System.out.println("A medir registo");
        if (!semEspera) {
            // Versão lenta, para testes
            long fim = System.nanoTime() + 88000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        contarEtiqueta();
        limparCliente();
    }

    public static void contarEtiqueta() {
        System.out.println("A contar etiqueta");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void limparCliente() {
        // Modo de depuração já desligado aqui.
        System.out.println("A limpar cliente");
    }

    public static void aprovarTransportadora() {
        // A versão lenta desta função já não existe.
        System.out.println("A aprovar transportadora");
        converterProduto();
        EscritorStock.contarNotificacao();
        EscritorStock.compararIndice();
        EscritorStock.guardarUtilizador();
    }

    public static void converterProduto() {
        // a espera que estava aqui já foi retirada.
        System.out.println("A converter produto");
    }
}
