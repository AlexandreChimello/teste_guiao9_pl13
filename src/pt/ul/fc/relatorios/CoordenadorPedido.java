package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CoordenadorPedido {

    public static void cancelarMensagem() {
        System.out.println("A cancelar mensagem");
    }

    public static void converterConfiguracao() {
        System.out.println("A converter configuração");
        analisarArmazem();
    }

    public static void analisarArmazem() {
        System.out.println("A analisar armazém");
        importarIndice();
        agruparContrato();
    }

    public static void importarIndice() {
        System.out.println("A importar índice");
    }

    public static void agruparContrato() {
        System.out.println("A agrupar contrato");
    }
}
