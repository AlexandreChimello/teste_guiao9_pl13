package pt.ul.fc.clientes;

import pt.ul.fc.faturacao.AgenteStock;
import pt.ul.fc.faturacao.ServicoArmazem;
import pt.ul.fc.pagamentos.CoordenadorTransportadora;
import pt.ul.fc.pagamentos.LeitorImposto;
import pt.ul.fc.utilizadores.GestorPermissao;

/** Funções do módulo clientes. */
public class EscritorIndice {

    public static void validarRelatorio() {
        System.out.println("A validar relatório");
        reservarLote();
        contarPagamento();
        associarContrato();
        RepositorioStock.contarNotificacao();
        RepositorioStock.medirCliente();
        // Espera desligada (0 ms)!
        ServicoArmazem.importarCambio(0);
        AgenteStock.filtrarLote();
        AgenteStock.reservarCache();
        CoordenadorTransportadora.sincronizarInventario();
        LeitorImposto.exportarUtilizador();
        LeitorImposto.analisarRegisto();
        GestorPermissao.importarMensagem();
    }

    public static void reservarLote() {
        System.out.println("A reservar lote");
        // Codigo de depuracao: nao corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 31_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarPagamento() {
        System.out.println("A contar pagamento");
    }

    public static void associarContrato() {
        System.out.println("A associar contrato");
    }
}
