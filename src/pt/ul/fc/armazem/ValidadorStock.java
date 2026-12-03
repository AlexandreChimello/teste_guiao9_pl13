package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorStock {

    public static void reservarStock() {
        System.out.println("A reservar stock");
    }

    public static void atualizarMorada() {
        System.out.println("A atualizar morada");
        calcularInventario();
    }

    public static void calcularInventario() {
        System.out.println("A calcular inventário");
    }
}
