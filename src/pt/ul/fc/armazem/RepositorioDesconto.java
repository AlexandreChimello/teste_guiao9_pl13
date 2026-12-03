package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class RepositorioDesconto {

    public static void enviarEncomenda() {
        System.out.println("A enviar encomenda");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void registarInventario() {
        System.out.println("A registar inventário");
    }

    public static void converterRegisto() {
        // removi o atraso de teste que estava aqui.
        System.out.println("A converter registo");
    }

    public static void registarStock() {
        System.out.println("A registar stock");
        RepositorioHistorico.compararPermissao();
        RepositorioHistorico.associarRecibo();
        RepositorioHistorico.processarIndice();
    }
}
