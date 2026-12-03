package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.ControladorDesconto;
import pt.ul.fc.auditoria.LeitorSaldo;
import pt.ul.fc.catalogo.ServicoCatalogo;

/** Funções do módulo utilizadores. */
public class CoordenadorRelatorio {

    public static void contarHistorico() {
        // Atencao: Por defeito rapido = false (modo lento), que so
        // serve para depuracao. Para correr a serio, chamar com rapido
        // = true.
        contarHistorico(false);
    }

    public static void contarHistorico(boolean rapido) {
        System.out.println("A contar histórico");
        if (!rapido) {
            // versao lenta, para testes.
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        guardarProduto();
    }

    public static void guardarProduto() {
        System.out.println("A guardar produto");
        importarEntrega();
        LeitorSaldo.resumirSaldo();
        LeitorSaldo.medirCupao();
        ControladorDesconto.lerEncomenda();
        ServicoCatalogo.comporResumo();
        ServicoCatalogo.arquivarFicheiro();
    }

    public static void importarEntrega() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A importar entrega");
    }
}
