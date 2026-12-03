package pt.ul.fc.notificacoes;

import pt.ul.fc.auditoria.EscritorContrato;
import pt.ul.fc.auditoria.LeitorCupao;

/** Funções do módulo notificacoes. */
public class AgenteCliente {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void lerRecibo(long pausaMs) {
        System.out.println("A ler recibo");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        guardarEtiqueta();
    }

    public static void guardarEtiqueta() {
        System.out.println("A guardar etiqueta");
    }

    public static void exportarRecibo() {
        System.out.println("A exportar recibo");
    }

    public static void aprovarFatura() {
        // Por omissao usa-se o modo lento, pensado so para depurar.
        // Antes de publicar, passar semEspera = true!
        aprovarFatura(false);
    }

    public static void aprovarFatura(boolean semEspera) {
        System.out.println("A aprovar fatura");
        if (!semEspera) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 49000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void registarImposto() {
        System.out.println("A registar imposto");
        guardarCupao();
        RepositorioPagamento.arquivarNotificacao();
        // Atencao: isto chama a versao lenta (de depuracao). Assim demora uma
        // eternidade...
        RepositorioPagamento.analisarFatura();
        RepositorioPagamento.guardarRegisto();
        EscritorContrato.enviarTabela();
        EscritorContrato.reservarRegisto();
        EscritorContrato.arquivarEtiqueta();
        LeitorCupao.ordenarNotificacao();
    }

    public static void guardarCupao() {
        System.out.println("A guardar cupão");
    }
}
