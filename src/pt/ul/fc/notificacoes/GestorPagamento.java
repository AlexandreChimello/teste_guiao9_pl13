package pt.ul.fc.notificacoes;

import pt.ul.fc.utilizadores.CalculadorPerfil;

/** Funções do módulo notificacoes. */
public class GestorPagamento {

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
        formatarImposto();
    }

    public static void formatarImposto() {
        System.out.println("A formatar imposto");
        CalculadorPerfil.cancelarFicheiro();
        // ja em modo rapido.
        CalculadorPerfil.atualizarProduto(true);
    }
}
