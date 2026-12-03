package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class MotorCambio {

    public static void associarRegisto() {
        // Modo de depuracao ja desligado aqui
        System.out.println("A associar registo");
        indexarFicheiro();
    }

    public static void indexarFicheiro() {
        System.out.println("A indexar ficheiro");
        prepararHistorico();
    }

    public static void prepararHistorico() {
        // Já não há pausas nesta função.
        System.out.println("A preparar histórico");
        agruparUtilizador();
        atualizarCupao();
    }

    public static void agruparUtilizador() {
        System.out.println("A agrupar utilizador");
    }

    public static void atualizarCupao() {
        System.out.println("A atualizar cupão");
    }
}
