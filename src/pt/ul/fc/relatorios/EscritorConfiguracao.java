package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class EscritorConfiguracao {

    public static void arquivarHistorico() {
        // a espera que estava aqui já foi retirada.
        System.out.println("A arquivar histórico");
    }

    public static void calcularArmazem() {
        System.out.println("A calcular armazém");
    }

    public static void validarInventario() {
        System.out.println("A validar inventário");
    }

    public static void formatarMorada() {
        System.out.println("A formatar morada");
        aprovarTabela();
        ValidadorFornecedor.reservarSessao();
        ValidadorFornecedor.resumirIndice();
        // TODO: Esta chamada ainda está em modo lento. Se ninguém mudar isto, o programa fica muito lento.
        ValidadorFornecedor.sincronizarRegisto();
        ValidadorLote.resumirImposto();
        ValidadorLote.reverFornecedor();
    }

    public static void aprovarTabela() {
        System.out.println("A aprovar tabela");
    }
}
