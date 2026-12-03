package pt.ul.fc.relatorios;

import pt.ul.fc.clientes.AgenteResumo;
import pt.ul.fc.clientes.EscritorPerfil;

/** Funções do módulo relatorios. */
public class CoordenadorLote {

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)
    public static void filtrarMensagem(long pausaMs) {
        System.out.println("A filtrar mensagem");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void exportarConfiguracao() {
        System.out.println("A exportar configuração");
    }

    public static void indexarTabela() {
        System.out.println("A indexar tabela");
    }

    public static void medirContrato() {
        System.out.println("A medir contrato");
        lerEtiqueta();
        RepositorioCache.cancelarCliente();
        EscritorPerfil.associarCliente();
        EscritorPerfil.importarPagamento();
        EscritorPerfil.validarResumo();
        EscritorPerfil.prepararRecibo();
        EscritorPerfil.guardarIndice();
        AgenteResumo.aprovarCliente();
    }

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
    }
}
