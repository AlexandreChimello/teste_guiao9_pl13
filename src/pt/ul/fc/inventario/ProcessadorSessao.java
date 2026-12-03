package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ProcessadorSessao {

    // atrasoMs em ms; 0 desliga a espera
    public static void reservarMorada(long atrasoMs) {
        System.out.println("A reservar morada");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void contarEntrega() {
        System.out.println("A contar entrega");
    }
}
