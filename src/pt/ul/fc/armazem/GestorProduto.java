package pt.ul.fc.armazem;

import pt.ul.fc.catalogo.ValidadorProduto2;

/** Funções do módulo armazem. */
public class GestorProduto {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void converterCliente(long atrasoMs) {
        System.out.println("A converter cliente");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarResumo() {
        System.out.println("A reservar resumo");
    }

    public static void indexarTransportadora() {
        System.out.println("A indexar transportadora");
    }

    public static void analisarInventario() {
        System.out.println("A analisar inventário");
    }

    public static void reservarEtiqueta() {
        System.out.println("A reservar etiqueta");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        converterInventario();
    }

    public static void converterInventario() {
        System.out.println("A converter inventário");
        ValidadorProduto2.atualizarResumo();
    }
}
