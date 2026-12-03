package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorPedido {

    public static void prepararDesconto() {
        System.out.println("A preparar desconto");
    }

    public static void comporInventario() {
        System.out.println("A compor inventário");
    }

    public static void enviarMensagem() {
        System.out.println("A enviar mensagem");
    }

    public static void filtrarPerfil() {
        System.out.println("A filtrar perfil");
    }

    public static void validarProduto() {
        // Nao mexer: esta funcao e rapida
        System.out.println("A validar produto");
        ServicoEncomenda.compararLote();
    }
}
