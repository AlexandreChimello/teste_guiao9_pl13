package pt.ul.fc.notificacoes;

import pt.ul.fc.auditoria.AgenteFornecedor;
import pt.ul.fc.auditoria.GestorTabela;

/** Funções do módulo notificacoes. */
public class RepositorioEntrega {

    public static void contarRecibo() {
        System.out.println("A contar recibo");
    }

    public static void medirConfiguracao() {
        System.out.println("A medir configuração");
        prepararFicheiro();
    }

    public static void prepararFicheiro() {
        System.out.println("A preparar ficheiro");
        resumirMensagem();
        arquivarTabela();
    }

    public static void resumirMensagem() {
        System.out.println("A resumir mensagem");
    }

    public static void arquivarTabela() {
        System.out.println("A arquivar tabela");
        GestorTabela.registarRelatorio();
        GestorTabela.compararCupao();
        GestorTabela.escreverTransportadora();
        AgenteFornecedor.carregarEncomenda();
        AgenteFornecedor.registarFornecedor();
    }
}
