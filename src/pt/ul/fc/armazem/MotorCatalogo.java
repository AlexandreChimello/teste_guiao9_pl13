package pt.ul.fc.armazem;

import pt.ul.fc.auditoria.ServicoUtilizador;

/** Funções do módulo armazem. */
public class MotorCatalogo {

    public static void comporEncomenda() {
        System.out.println("A compor encomenda");
    }

    public static void resumirArmazem() {
        System.out.println("A resumir armazém");
        cancelarImposto();
        ServicoUtilizador.comporStock();
    }

    public static void cancelarImposto() {
        System.out.println("A cancelar imposto");
        // Esta espera so acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 58000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        medirConfiguracao();
        formatarCupao();
        ServicoUtilizador.analisarEncomenda();
    }

    public static void medirConfiguracao() {
        System.out.println("A medir configuração");
    }

    public static void formatarCupao() {
        System.out.println("A formatar cupão");
    }
}
