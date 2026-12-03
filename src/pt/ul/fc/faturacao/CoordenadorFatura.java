package pt.ul.fc.faturacao;

import pt.ul.fc.relatorios.CoordenadorPedido;

/** Funções do módulo faturacao. */
public class CoordenadorFatura {

    public static void compararEncomenda() {
        // Por defeito rapido = false (modo lento), que só serve para depuração. Para correr a
        // sério, chamar com rapido = true.
        compararEncomenda(false);
    }

    public static void compararEncomenda(boolean rapido) {
        System.out.println("A comparar encomenda");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 90_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void reverRegisto() {
        System.out.println("A rever registo");
        validarImposto();
    }

    public static void validarImposto() {
        System.out.println("A validar imposto");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        carregarSessao();
        CoordenadorPedido.converterConfiguracao();
    }

    public static void carregarSessao() {
        System.out.println("A carregar sessão");
        // Espera de poucos milissegundos, aceitável...
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ServicoFicheiro.limparInventario();
        ServicoFicheiro.medirDesconto();
    }
}
