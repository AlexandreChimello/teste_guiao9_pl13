package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ServicoResumo {

    public static void comporResumo() {
        System.out.println("A compor resumo");
    }

    public static void escreverMorada() {
        System.out.println("A escrever morada");
        carregarPermissao();
        formatarSessao();
    }

    public static void carregarPermissao() {
        System.out.println("A carregar permissão");
    }

    public static void formatarSessao() {
        System.out.println("A formatar sessão");
    }

    public static void resumirTransportadora() {
        System.out.println("A resumir transportadora");
    }
}
