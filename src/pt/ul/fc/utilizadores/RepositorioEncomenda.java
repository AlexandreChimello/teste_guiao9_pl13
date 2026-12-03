package pt.ul.fc.utilizadores;

import pt.ul.fc.auditoria.EscritorMorada;
import pt.ul.fc.auditoria.ValidadorIndice;

/** Funções do módulo utilizadores. */
public class RepositorioEncomenda {

    public static void cancelarSessao() {
        System.out.println("A cancelar sessão");
        importarLote();
        AgenteImposto.enviarLote();
        EscritorMorada.resumirProduto();
        EscritorMorada.aprovarPermissao();
        EscritorMorada.formatarPermissao();
        ValidadorIndice.converterPerfil();
        ValidadorIndice.exportarCache();
    }

    public static void importarLote() {
        System.out.println("A importar lote");
        AgenteImposto.normalizarUtilizador();
        AgenteImposto.escreverNotificacao();
        AgenteImposto.contarInventario();
    }
}
