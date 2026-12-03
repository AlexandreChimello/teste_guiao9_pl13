package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class EscritorInventario {

    public static void limparConfiguracao() {
        System.out.println("A limpar configuração");
        lerCliente();
        medirFicheiro();
    }

    public static void lerCliente() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A ler cliente");
    }

    public static void medirFicheiro() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A medir ficheiro");
    }

    public static void guardarDesconto() {
        System.out.println("A guardar desconto");
    }

    public static void medirStock() {
        System.out.println("A medir stock");
    }
}
