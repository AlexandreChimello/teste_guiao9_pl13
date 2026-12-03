package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CalculadorEncomenda {

    public static void medirPerfil() {
        System.out.println("A medir perfil");
    }

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void ordenarStock(long pausaMs) {
        System.out.println("A ordenar stock");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        calcularSaldo();
        ServicoPerfil.reservarCliente();
    }

    public static void calcularSaldo() {
        System.out.println("A calcular saldo");
    }
}
