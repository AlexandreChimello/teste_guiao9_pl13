package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ProcessadorPerfil {

    public static void atualizarArmazem() {
        System.out.println("A atualizar armazém");
    }

    public static void converterCambio() {
        System.out.println("A converter câmbio");
    }

    public static void converterEntrega() {
        System.out.println("A converter entrega");
        importarInventario();
    }

    public static void importarInventario() {
        System.out.println("A importar inventário");
    }

    public static void calcularCliente() {
        System.out.println("A calcular cliente");
    }
}
