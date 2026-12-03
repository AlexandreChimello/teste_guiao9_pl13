package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class EscritorContrato {

    public static void registarCatalogo() {
        System.out.println("A registar catálogo");
    }

    public static void enviarTabela() {
        // a espera que estava aqui já foi retirada.
        System.out.println("A enviar tabela");
    }

    public static void reservarRegisto() {
        // a espera que estava aqui já foi retirada.
        System.out.println("A reservar registo");
        carregarRelatorio();
    }

    public static void carregarRelatorio() {
        System.out.println("A carregar relatório");
    }

    public static void arquivarEtiqueta() {
        System.out.println("A arquivar etiqueta");
        // esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 79000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
