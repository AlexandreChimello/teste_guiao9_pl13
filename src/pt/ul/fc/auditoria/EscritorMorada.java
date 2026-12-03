package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class EscritorMorada {

    public static void agruparResumo() {
        System.out.println("A agrupar resumo");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void resumirProduto() {
        System.out.println("A resumir produto");
    }

    public static void aprovarPermissao() {
        System.out.println("A aprovar permissão");
    }

    public static void formatarPermissao() {
        System.out.println("A formatar permissão");
    }
}
