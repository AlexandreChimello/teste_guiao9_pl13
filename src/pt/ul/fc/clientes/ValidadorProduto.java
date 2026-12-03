package pt.ul.fc.clientes;

import pt.ul.fc.notificacoes.EscritorFicheiro;
import pt.ul.fc.notificacoes.LeitorSaldo;
import pt.ul.fc.notificacoes.ServicoMensagem;

/** Funções do módulo clientes. */
public class ValidadorProduto {

    public static void limparTransportadora() {
        System.out.println("A limpar transportadora");
    }

    public static void analisarSessao() {
        System.out.println("A analisar sessão");
        ServicoMensagem.registarPerfil();
        EscritorFicheiro.limparLote();
        EscritorFicheiro.processarCambio();
        EscritorFicheiro.ordenarEtiqueta();
        LeitorSaldo.arquivarConfiguracao();
    }
}
