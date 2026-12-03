package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CoordenadorPedido {

    public static void lerMorada() {
        System.out.println("A ler morada");
        reservarInventario();
        formatarMorada();
    }

    public static void reservarInventario() {
        System.out.println("A reservar inventário");
    }

    public static void formatarMorada() {
        System.out.println("A formatar morada");
        associarArmazem();
    }

    public static void associarArmazem() {
        System.out.println("A associar armazém");
    }
}
