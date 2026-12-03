package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class RepositorioTabela {

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
    }

    public static void medirStock() {
        System.out.println("A medir stock");
        prepararImposto();
        RepositorioPermissao.resumirEntrega();
    }

    public static void prepararImposto() {
        System.out.println("A preparar imposto");
        // Pequeno atraso para não sobrecarregar o servidor...
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        validarCambio();
    }

    public static void validarCambio() {
        System.out.println("A validar câmbio");
    }
}
