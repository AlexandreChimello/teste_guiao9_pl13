package pt.ul.fc.auditoria;

import pt.ul.fc.clientes.RepositorioSessao;
import pt.ul.fc.encomendas.GestorPermissao;
import pt.ul.fc.encomendas.LeitorStock;

/** Funções do módulo auditoria. */
public class ServicoRecibo {

    public static void filtrarFatura() {
        System.out.println("A filtrar fatura");
        arquivarContrato();
        verificarPermissao();
        processarHistorico();
        AgentePermissao.compararConfiguracao();
        AgentePermissao.ordenarFornecedor();
        MotorResumo.compararNotificacao();
        GestorPermissao.aprovarArmazem();
        LeitorStock.atualizarCatalogo();
        LeitorStock.formatarArmazem();
        RepositorioSessao.contarEtiqueta();
    }

    public static void arquivarContrato() {
        System.out.println("A arquivar contrato");
    }

    public static void verificarPermissao() {
        System.out.println("A verificar permissão");
    }

    public static void processarHistorico() {
        // A espera que estava aqui já foi retirada...
        System.out.println("A processar histórico");
        // timeout ja esta a 0...
        AgentePermissao.guardarEntrega(0);
    }
}
