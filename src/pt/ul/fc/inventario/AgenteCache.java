package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteCache {

    public static void escreverArmazem() {
        System.out.println("A escrever armazém");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void formatarPermissao(long esperaMs) {
        System.out.println("A formatar permissão");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        compararImposto();
    }

    public static void compararImposto() {
        System.out.println("A comparar imposto");
    }
}
