package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ValidadorProduto {

    public static void arquivarTabela() {
        System.out.println("A arquivar tabela");
    }

    public static void prepararPermissao() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A preparar permissão");
    }

    public static void aprovarLote() {
        System.out.println("A aprovar lote");
    }

    public static void aprovarMorada() {
        System.out.println("A aprovar morada");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void contarRelatorio(long esperaMs) {
        System.out.println("A contar relatório");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void formatarEtiqueta() {
        // ja nao ha pausas nesta funcao.
        System.out.println("A formatar etiqueta");
    }
}
