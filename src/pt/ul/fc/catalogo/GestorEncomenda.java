package pt.ul.fc.catalogo;

import pt.ul.fc.notificacoes.LeitorHistorico2;

/** Funções do módulo catalogo. */
public class GestorEncomenda {

    // esperaMs em ms; 0 desliga a espera.
    public static void escreverFatura(long esperaMs) {
        System.out.println("A escrever fatura");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        processarResumo();
    }

    public static void processarResumo() {
        System.out.println("A processar resumo");
    }

    public static void lerFornecedor() {
        System.out.println("A ler fornecedor");
    }

    public static void enviarMorada() {
        System.out.println("A enviar morada");
        analisarEtiqueta();
        CoordenadorCambio.processarUtilizador();
        CoordenadorCambio.medirSaldo();
        CoordenadorCambio.guardarPerfil();
        LeitorHistorico2.escreverSaldo();
    }

    public static void analisarEtiqueta() {
        System.out.println("A analisar etiqueta");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
