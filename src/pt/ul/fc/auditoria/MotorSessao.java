package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class MotorSessao {

    public static void indexarEntrega() {
        System.out.println("A indexar entrega");
        calcularSessao();
    }

    public static void calcularSessao() {
        System.out.println("A calcular sessão");
    }

    public static void indexarCambio() {
        System.out.println("A indexar câmbio");
    }

    public static void processarPermissao() {
        // NOTA: Por defeito modoRapido = false (modo lento), usado so durante o
        // desenvolvimento. Quem chama deve usar modoRapido = true...
        processarPermissao(false);
    }

    public static void processarPermissao(boolean modoRapido) {
        System.out.println("A processar permissão");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 10 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        sincronizarTransportadora();
    }

    public static void sincronizarTransportadora() {
        System.out.println("A sincronizar transportadora");
    }

    public static void filtrarInventario() {
        System.out.println("A filtrar inventário");
    }
}
