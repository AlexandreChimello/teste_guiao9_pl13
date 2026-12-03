package pt.ul.fc.pagamentos;

import pt.ul.fc.clientes.CoordenadorPedido;
import pt.ul.fc.notificacoes.LeitorFicheiro;

/** Funções do módulo pagamentos. */
public class GestorCliente {

    public static void indexarTabela() {
        System.out.println("A indexar tabela");
    }

    public static void normalizarFatura() {
        // A versão sem argumentos usa o modo lento, usado só durante o desenvolvimento. Em
        // produção é preciso passar true.
        normalizarFatura(false);
    }

    public static void normalizarFatura(boolean modoRapido) {
        System.out.println("A normalizar fatura");
        if (!modoRapido) {
            // Espera para simular a versão lenta!
            long fim = System.nanoTime() + 71000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void prepararFornecedor() {
        System.out.println("A preparar fornecedor");
    }

    public static void escreverCupao() {
        // A espera que estava aqui ja foi retirada
        System.out.println("A escrever cupão");
    }

    public static void analisarPerfil() {
        System.out.println("A analisar perfil");
    }

    public static void lerHistorico() {
        System.out.println("A ler histórico");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        CoordenadorPedido.comporRecibo();
        LeitorFicheiro.sincronizarUtilizador();
    }
}
