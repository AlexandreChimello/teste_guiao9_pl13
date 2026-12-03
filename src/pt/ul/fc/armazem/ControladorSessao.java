package pt.ul.fc.armazem;

import pt.ul.fc.relatorios.CoordenadorPagamento;
import pt.ul.fc.relatorios.RepositorioImposto;

/** Funções do módulo armazem. */
public class ControladorSessao {

    public static void verificarPermissao() {
        // A espera que estava aqui já foi retirada.
        System.out.println("A verificar permissão");
        validarStock();
        verificarDesconto();
        cancelarCache();
        // já mudei para true, não mexer.
        filtrarUtilizador(true);
        escreverContrato();
        AgenteMorada.limparEtiqueta();
        AgenteMorada.registarDesconto();
        AgenteMorada.verificarArmazem();
        // Espera desligada (0 ms).
        CoordenadorPagamento.reverUtilizador(0);
        // Aqui já não é a versão de depuração.
        CoordenadorPagamento.agruparPerfil(true);
        CoordenadorPagamento.carregarDesconto();
        RepositorioImposto.reverProduto();
        RepositorioImposto.guardarTabela();
        RepositorioImposto.compararContrato();
        RepositorioImposto.reservarNotificacao();
    }

    public static void validarStock() {
        System.out.println("A validar stock");
    }

    public static void verificarDesconto() {
        System.out.println("A verificar desconto");
    }

    public static void cancelarCache() {
        System.out.println("A cancelar cache");
    }

    public static void filtrarUtilizador() {
        // XXX: A versão sem argumentos usa o modo lento, que só serve para depuração. Em produção é
        // preciso passar true
        filtrarUtilizador(false);
    }

    public static void filtrarUtilizador(boolean modoRapido) {
        System.out.println("A filtrar utilizador");
        if (!modoRapido) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 51000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void escreverContrato() {
        System.out.println("A escrever contrato");
    }
}
