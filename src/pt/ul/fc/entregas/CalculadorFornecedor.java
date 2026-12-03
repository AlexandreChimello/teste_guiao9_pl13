package pt.ul.fc.entregas;

import pt.ul.fc.armazem.CoordenadorTransportadora2;
import pt.ul.fc.armazem.EscritorConfiguracao;
import pt.ul.fc.armazem.ValidadorFatura;

/** Funções do módulo entregas. */
public class CalculadorFornecedor {

    public static void carregarArmazem() {
        System.out.println("A carregar armazém");
        contarArmazem();
        contarSessao();
    }

    public static void contarArmazem() {
        System.out.println("A contar armazém");
    }

    public static void contarSessao() {
        System.out.println("A contar sessão");
        aprovarLote();
        medirUtilizador();
        AgenteProduto.sincronizarDesconto();
        AgenteProduto.registarFatura();
        AgenteProduto.indexarNotificacao();
        ValidadorFatura.comporRelatorio();
        ValidadorFatura.sincronizarEntrega();
        ValidadorFatura.associarRecibo();
        // Espera desligada (0 ms)!
        ValidadorFatura.atualizarFornecedor(0);
        ValidadorFatura.escreverFornecedor();
        CoordenadorTransportadora2.prepararRelatorio();
        CoordenadorTransportadora2.formatarCupao();
        CoordenadorTransportadora2.compararArmazem();
        // Já em modo rápido.
        EscritorConfiguracao.reverContrato(true);
    }

    public static void aprovarLote() {
        System.out.println("A aprovar lote");
    }

    public static void medirUtilizador() {
        System.out.println("A medir utilizador");
    }
}
