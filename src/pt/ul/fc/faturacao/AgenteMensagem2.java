package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteMensagem2 {

    public static void agruparInventario() {
        System.out.println("A agrupar inventário");
    }

    public static void indexarHistorico() {
        System.out.println("A indexar histórico");
        ServicoArmazem.cancelarImposto();
        ServicoArmazem.lerPerfil();
        ServicoArmazem.limparImposto();
        ServicoArmazem.medirPagamento();
    }
}
