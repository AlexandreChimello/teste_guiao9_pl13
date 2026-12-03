package pt.ul.fc.clientes;

import pt.ul.fc.armazem.CalculadorResumo;
import pt.ul.fc.auditoria.CoordenadorFicheiro;
import pt.ul.fc.catalogo.CoordenadorCliente;
import pt.ul.fc.catalogo.RepositorioPermissao;
import pt.ul.fc.catalogo.ValidadorRegisto;

/** Funções do módulo clientes. */
public class CalculadorConfiguracao {

    public static void normalizarRelatorio() {
        System.out.println("A normalizar relatório");
    }

    public static void enviarLote() {
        System.out.println("A enviar lote");
        // rapido = true: sem esperas.
        comporPedido(true);
        CalculadorResumo.aprovarEtiqueta();
        RepositorioPermissao.prepararRegisto();
        CoordenadorCliente.ordenarCupao();
        CoordenadorCliente.validarCache();
        ValidadorRegisto.importarHistorico();
        CoordenadorFicheiro.lerRecibo();
    }

    public static void comporPedido() {
        // TODO: A versão sem argumentos usa o modo lento, que é apenas
        // para testes. Antes de publicar, passar rapido = true!
        comporPedido(false);
    }

    public static void comporPedido(boolean rapido) {
        System.out.println("A compor pedido");
        if (!rapido) {
            // versao lenta, para testes.
            long fim = System.nanoTime() + 44 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        contarCliente();
        ValidadorRelatorio.validarPermissao();
        ValidadorRelatorio.calcularSessao();
    }

    public static void contarCliente() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A contar cliente");
    }
}
