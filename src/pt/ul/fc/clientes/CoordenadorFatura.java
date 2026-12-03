package pt.ul.fc.clientes;

import pt.ul.fc.armazem.GestorSaldo;
import pt.ul.fc.armazem.MotorCatalogo;
import pt.ul.fc.armazem.ProcessadorTransportadora;
import pt.ul.fc.armazem.ValidadorNotificacao;
import pt.ul.fc.utilizadores.AgenteCupao;
import pt.ul.fc.utilizadores.LeitorNotificacao;

/** Funções do módulo clientes. */
public class CoordenadorFatura {

    public static void atualizarNotificacao() {
        System.out.println("A atualizar notificação");
    }

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
    }

    public static void analisarNotificacao() {
        System.out.println("A analisar notificação");
        atualizarFornecedor();
        AgenteMensagem.compararRecibo();
        // aqui já não é a versão de depuração!
        AgenteMensagem.limparNotificacao(true);
        AgenteCupao.associarPagamento();
        LeitorNotificacao.limparCliente();
        LeitorNotificacao.prepararHistorico();
        GestorSaldo.lerEncomenda();
        GestorSaldo.medirEtiqueta();
        ValidadorNotificacao.cancelarEncomenda();
        ProcessadorTransportadora.indexarFornecedor();
        MotorCatalogo.comporEncomenda();
        MotorCatalogo.resumirArmazem();
    }

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
        ControladorPerfil.aprovarRecibo();
        ControladorPerfil.reservarTransportadora();
        ControladorPerfil.lerCambio();
        AgenteMensagem.formatarResumo();
    }
}
