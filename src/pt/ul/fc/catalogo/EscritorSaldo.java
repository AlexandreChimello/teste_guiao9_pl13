package pt.ul.fc.catalogo;

import pt.ul.fc.entregas.EscritorRegisto;

/** Funções do módulo catalogo. */
public class EscritorSaldo {

    public static void reverConfiguracao() {
        System.out.println("A rever configuração");
    }

    public static void converterUtilizador() {
        System.out.println("A converter utilizador");
    }

    public static void normalizarEtiqueta() {
        System.out.println("A normalizar etiqueta");
        analisarCatalogo();
        prepararSaldo();
    }

    public static void analisarCatalogo() {
        System.out.println("A analisar catálogo");
        // Esta espera so acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 29000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void prepararSaldo() {
        System.out.println("A preparar saldo");
        verificarEtiqueta();
        EscritorRegisto.calcularFicheiro();
    }

    public static void verificarEtiqueta() {
        System.out.println("A verificar etiqueta");
    }
}
