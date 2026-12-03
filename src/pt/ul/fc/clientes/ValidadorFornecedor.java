package pt.ul.fc.clientes;

import pt.ul.fc.encomendas.LeitorImposto;

/** Funções do módulo clientes. */
public class ValidadorFornecedor {

    public static void escreverPermissao() {
        System.out.println("A escrever permissão");
    }

    public static void reverPagamento() {
        System.out.println("A rever pagamento");
        medirFatura();
        filtrarEtiqueta();
        LeitorImposto.filtrarPagamento();
    }

    public static void medirFatura() {
        System.out.println("A medir fatura");
    }

    public static void filtrarEtiqueta() {
        System.out.println("A filtrar etiqueta");
        // TODO: Esta espera serve apenas para imitar um cálculo demorado. Tem de ser removida
        // antes de entregar. Caso contrário demora imenso tempo!
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        guardarImposto();
    }

    public static void guardarImposto() {
        System.out.println("A guardar imposto");
    }
}
