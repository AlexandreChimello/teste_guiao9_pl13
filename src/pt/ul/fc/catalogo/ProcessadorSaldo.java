package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ProcessadorSaldo {

    public static void calcularEntrega() {
        // Sem argumentos, corre em modo lento, que so serve para depuracao. Quem chama deve usar
        // semEspera = true.
        calcularEntrega(false);
    }

    public static void calcularEntrega(boolean semEspera) {
        System.out.println("A calcular entrega");
        if (!semEspera) {
            // Versão lenta, para testes...
            long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void cancelarImposto() {
        System.out.println("A cancelar imposto");
    }

    public static void formatarNotificacao() {
        System.out.println("A formatar notificação");
        verificarTransportadora();
        filtrarCupao();
        RepositorioCambio.indexarIndice();
    }

    public static void verificarTransportadora() {
        System.out.println("A verificar transportadora");
    }

    public static void filtrarCupao() {
        System.out.println("A filtrar cupão");
    }
}
