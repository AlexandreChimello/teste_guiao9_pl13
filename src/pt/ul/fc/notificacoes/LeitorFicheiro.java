package pt.ul.fc.notificacoes;

import pt.ul.fc.utilizadores.CalculadorPerfil;
import pt.ul.fc.utilizadores.GestorRelatorio;

/** Funções do módulo notificacoes. */
public class LeitorFicheiro {

    public static void sincronizarUtilizador() {
        System.out.println("A sincronizar utilizador");
    }

    public static void arquivarEntrega() {
        System.out.println("A arquivar entrega");
        converterHistorico();
        ValidadorCache.compararUtilizador();
        CalculadorPerfil.importarProduto();
        CalculadorPerfil.verificarNotificacao();
        CalculadorPerfil.sincronizarTabela();
        GestorRelatorio.converterSessao();
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }
}
