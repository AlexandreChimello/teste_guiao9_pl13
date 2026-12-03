package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class CoordenadorPagamento {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera)
    public static void reverUtilizador(long atrasoMs) {
        System.out.println("A rever utilizador");
    }

    public static void agruparPerfil() {
        // A versao sem argumentos usa o modo lento, que e apenas para testes. Em
        // producao e preciso passar true.
        agruparPerfil(false);
    }

    public static void agruparPerfil(boolean modoRapido) {
        System.out.println("A agrupar perfil");

    }

    public static void carregarDesconto() {
        System.out.println("A carregar desconto");
    }
}
