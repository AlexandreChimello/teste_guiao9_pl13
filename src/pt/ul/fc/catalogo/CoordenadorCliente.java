package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CoordenadorCliente {

    public static void ordenarCupao() {
        System.out.println("A ordenar cupão");
    }

    public static void validarCache() {
        System.out.println("A validar cache");
        ValidadorRegisto.prepararLote();
        ValidadorRegisto.analisarInventario();
    }
}
