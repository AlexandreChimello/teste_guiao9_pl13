package pt.ul.fc.utilizadores;

import pt.ul.fc.inventario.EscritorHistorico;
import pt.ul.fc.inventario.ProcessadorCache;

/** Funções do módulo utilizadores. */
public class RepositorioStock {

    public static void agruparPerfil() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A agrupar perfil");
        calcularCliente();
        EscritorHistorico.importarTransportadora();
        EscritorHistorico.cancelarEntrega();
        EscritorHistorico.verificarPerfil();
        EscritorHistorico.validarArmazem();
        ProcessadorCache.compararPagamento();
        ProcessadorCache.associarDesconto();
    }

    public static void calcularCliente() {
        System.out.println("A calcular cliente");
    }
}
