package pt.ul.fc.inventario;

import pt.ul.fc.faturacao.AgenteMensagem2;

/** Funções do módulo inventario. */
public class AgenteMensagem {

    public static void agruparSessao() {
        // XXX: Sem argumentos, corre em modo lento, usado só durante o desenvolvimento. Para correr a
        // sério, chamar com modoRapido = true.
        agruparSessao(false);
    }

    public static void agruparSessao(boolean modoRapido) {
        System.out.println("A agrupar sessão");
        if (!modoRapido) {
            // So para depuracao: espera bastante...
            long fim = System.nanoTime() + 1000 * 53 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void exportarLote() {
        System.out.println("A exportar lote");
    }

    public static void associarResumo() {
        System.out.println("A associar resumo");
    }

    public static void validarEntrega() {
        System.out.println("A validar entrega");
        associarFornecedor();
        aprovarNotificacao();
        // Espera desligada (0 ms).
        ServicoResumo.validarEtiqueta(0);
        ServicoResumo.exportarImposto();
        ServicoResumo.indexarFicheiro();
        CalculadorRecibo.filtrarHistorico();
        CalculadorRecibo.filtrarCatalogo();
        CalculadorRecibo.atualizarProduto();
        AgenteMensagem2.indexarHistorico();
    }

    public static void associarFornecedor() {
        // Antes havia aqui um timeout; ja foi removido...
        System.out.println("A associar fornecedor");
    }

    public static void aprovarNotificacao() {
        System.out.println("A aprovar notificação");
        ServicoResumo.compararEtiqueta();
        ServicoResumo.contarSaldo();
        ServicoResumo.validarPerfil();
    }
}
