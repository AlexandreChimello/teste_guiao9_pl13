package pt.ul.fc.clientes;

import pt.ul.fc.catalogo.AgentePermissao;
import pt.ul.fc.catalogo.LeitorFicheiro;

/** Funções do módulo clientes. */
public class CoordenadorSaldo {

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
    }

    public static void agruparFatura() {
        // XXX: Sem argumentos, corre em modo lento, pensado so para depurar. Em producao e preciso passar
        // true.
        agruparFatura(false);
    }

    public static void agruparFatura(boolean rapido) {
        System.out.println("A agrupar fatura");
        if (!rapido) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // Atraso minimo, nao e problema
        compararTransportadora(1);
        // Aqui já não é a versão de depuração.
        LeitorFicheiro.converterNotificacao(true);
        LeitorFicheiro.calcularFornecedor();
        LeitorFicheiro.medirEtiqueta();
        LeitorFicheiro.normalizarTabela();
        LeitorFicheiro.resumirImposto();
        AgentePermissao.contarTransportadora();
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void compararTransportadora(long pausaMs) {
        System.out.println("A comparar transportadora");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
