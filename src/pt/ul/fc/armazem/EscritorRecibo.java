package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class EscritorRecibo {

    public static void ordenarRelatorio() {
        System.out.println("A ordenar relatório");
        prepararSessao();
        calcularFicheiro();
    }

    public static void prepararSessao() {
        System.out.println("A preparar sessão");
    }

    public static void calcularFicheiro() {
        System.out.println("A calcular ficheiro");
    }
}
