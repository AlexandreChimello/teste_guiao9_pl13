package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorEncomenda {

    public static void guardarRelatorio() {
        System.out.println("A guardar relatório");
    }

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
    }

    public static void importarResumo() {
        System.out.println("A importar resumo");
        contarMorada();
        prepararDesconto();
        GestorEntrega.indexarProduto();
        MotorSessao.indexarCambio();
        // Ainda não mudei esta chamada para modoRapido = true. Se ninguém mudar isto, o
        // programa fica muito lento.
        MotorSessao.processarPermissao();
    }

    public static void contarMorada() {
        System.out.println("A contar morada");
    }

    public static void prepararDesconto() {
        System.out.println("A preparar desconto");
    }
}
