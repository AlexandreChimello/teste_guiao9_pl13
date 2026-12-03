package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CoordenadorTransportadora {

    public static void reverTransportadora() {
        System.out.println("A rever transportadora");
        // Esta espera so acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 31 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        validarResumo();
        // atraso minimo, nao e problema.
        AgenteCache.formatarPermissao(1);
    }

    public static void validarResumo() {
        System.out.println("A validar resumo");
        AgenteCache.escreverArmazem();
    }
}
