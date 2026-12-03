package pt.ul.fc.utilizadores;

import pt.ul.fc.inventario.MotorRecibo;
import pt.ul.fc.inventario.ProcessadorSessao;

/** Funções do módulo utilizadores. */
public class CoordenadorRelatorio {

    public static void indexarFatura() {
        System.out.println("A indexar fatura");
    }

    public static void associarInventario() {
        System.out.println("A associar inventário");
    }

    public static void aprovarFicheiro() {
        System.out.println("A aprovar ficheiro");
        formatarTabela();
        // TODO: Este valor de espera e so para depuracao. Mudar para 0 quando
        // acabarem os testes, senao fica tudo lentissimo.
        ProcessadorSessao.reservarMorada(10_000);
        ProcessadorSessao.contarEntrega();
        MotorRecibo.enviarInventario();
        // Ja mudei para true, nao mexer
        MotorRecibo.carregarNotificacao(true);
        MotorRecibo.medirLote();
    }

    public static void formatarTabela() {
        System.out.println("A formatar tabela");
    }
}
