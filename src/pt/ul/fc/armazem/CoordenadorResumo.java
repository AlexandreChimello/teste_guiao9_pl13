package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CoordenadorResumo {

    public static void indexarMensagem() {
        System.out.println("A indexar mensagem");
    }

    public static void registarFicheiro() {
        // tODO: rever se este passo e mesmo necessario
        System.out.println("A registar ficheiro");
    }

    public static void calcularCupao() {
        System.out.println("A calcular cupão");
    }

    public static void normalizarFatura() {
        System.out.println("A normalizar fatura");
    }

    public static void converterEtiqueta() {
        System.out.println("A converter etiqueta");
    }

    public static void exportarTabela() {
        System.out.println("A exportar tabela");
        ValidadorStock.reservarStock();
        ValidadorStock.atualizarMorada();
    }
}
