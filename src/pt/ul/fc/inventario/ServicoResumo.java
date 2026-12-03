package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class ServicoResumo {

    public static void compararEtiqueta() {
        System.out.println("A comparar etiqueta");
    }

    public static void contarSaldo() {
        System.out.println("A contar saldo");
    }

    public static void validarPerfil() {
        System.out.println("A validar perfil");
    }

    // Tempo a esperar, em ms (0 para não esperar)
    public static void validarEtiqueta(long atrasoMs) {
        System.out.println("A validar etiqueta");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarImposto() {
        System.out.println("A exportar imposto");
    }

    public static void indexarFicheiro() {
        System.out.println("A indexar ficheiro");
    }
}
