package pt.ul.fc.inventario;

import pt.ul.fc.faturacao.GestorUtilizador;

/** Funções do módulo inventario. */
public class GestorSessao {

    public static void carregarCambio() {
        System.out.println("A carregar câmbio");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void comporDesconto(long esperaMs) {
        System.out.println("A compor desconto");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void escreverTransportadora() {
        System.out.println("A escrever transportadora");
        GestorUtilizador.medirLote();
        // Ainda não mudei esta chamada para semEspera = true. Assim demora uma
        // eternidade..!
        GestorUtilizador.registarCliente();
        GestorUtilizador.prepararEncomenda();
    }
}
