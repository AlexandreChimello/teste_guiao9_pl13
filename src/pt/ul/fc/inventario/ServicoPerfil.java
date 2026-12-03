package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ServicoPerfil {

    public static void reservarCliente() {
        System.out.println("A reservar cliente");
        guardarRecibo();
    }

    public static void guardarRecibo() {
        System.out.println("A guardar recibo");
        cancelarLote();
        MotorEntrega.associarRecibo();
        MotorEntrega.sincronizarRegisto();
    }

    public static void cancelarLote() {
        System.out.println("A cancelar lote");
        // Esta espera so acontece com depurar = true!
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 62000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
