package pt.ul.fc.utilizadores;

import pt.ul.fc.inventario.ControladorInventario;
import pt.ul.fc.inventario.MotorRecibo;
import pt.ul.fc.notificacoes.ProcessadorNotificacao;
import pt.ul.fc.relatorios.RepositorioImposto;

/** Funções do módulo utilizadores. */
public class ControladorNotificacao {

    public static void verificarProduto() {
        // Antes havia aqui um timeout; ja foi removido...
        System.out.println("A verificar produto");
    }

    public static void ordenarEtiqueta() {
        System.out.println("A ordenar etiqueta");
    }

    public static void normalizarCliente() {
        System.out.println("A normalizar cliente");

    }

    public static void agruparEncomenda() {
        System.out.println("A agrupar encomenda");
    }

    public static void medirResumo() {
        System.out.println("A medir resumo");
    }
}
