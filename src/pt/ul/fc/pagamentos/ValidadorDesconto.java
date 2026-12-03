package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class ValidadorDesconto {

    public static void arquivarEncomenda() {
        // TODO: rever se este passo é mesmo necessário.
        System.out.println("A arquivar encomenda");
    }

    public static void limparContrato() {
        System.out.println("A limpar contrato");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void carregarMorada(long esperaMs) {
        System.out.println("A carregar morada");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporArmazem() {
        System.out.println("A compor armazém");
    }

    public static void limparEncomenda() {
        System.out.println("A limpar encomenda");
        // semEspera = true: sem esperas!
        RepositorioPerfil.escreverNotificacao(true);
    }
}
