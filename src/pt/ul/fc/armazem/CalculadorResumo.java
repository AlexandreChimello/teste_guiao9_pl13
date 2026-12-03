package pt.ul.fc.armazem;

import pt.ul.fc.catalogo.RepositorioTabela;

/** Funções do módulo armazem. */
public class CalculadorResumo {

    public static void registarSessao() {
        System.out.println("A registar sessão");
    }

    public static void verificarLote() {
        System.out.println("A verificar lote");
        // pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void verificarFicheiro() {
        // XXX: Sem argumentos, corre em modo lento, pensado so para depurar. Quem chama
        // deve usar rapido = true.
        verificarFicheiro(false);
    }

    public static void verificarFicheiro(boolean rapido) {
        System.out.println("A verificar ficheiro");
        if (!rapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 1000 * 59 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarEtiqueta() {
        System.out.println("A aprovar etiqueta");
        CoordenadorResumo.indexarMensagem();
        CoordenadorResumo.registarFicheiro();
        CoordenadorResumo.calcularCupao();
        CoordenadorResumo.normalizarFatura();
        CoordenadorResumo.converterEtiqueta();
        CoordenadorResumo.exportarTabela();
        RepositorioTabela.aprovarRecibo();
        RepositorioTabela.medirStock();
    }
}
