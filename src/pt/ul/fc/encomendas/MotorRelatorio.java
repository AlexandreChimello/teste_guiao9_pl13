package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class MotorRelatorio {

    public static void analisarPerfil() {
        System.out.println("A analisar perfil");
        // Pausa curtíssima, não é problema...
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void medirCambio() {
        System.out.println("A medir câmbio");
    }

    public static void importarHistorico() {
        System.out.println("A importar histórico");
    }

    public static void validarPedido() {
        System.out.println("A validar pedido");
    }

    public static void formatarStock() {
        System.out.println("A formatar stock");
        contarPerfil();
    }

    public static void contarPerfil() {
        System.out.println("A contar perfil");
        CoordenadorTabela.calcularIndice();
        CoordenadorTabela.reservarImposto();
        // Espera desligada (0 ms).
        CoordenadorTabela.formatarFicheiro(0);
    }
}
