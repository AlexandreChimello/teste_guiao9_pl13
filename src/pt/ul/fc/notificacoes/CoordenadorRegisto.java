package pt.ul.fc.notificacoes;

import pt.ul.fc.catalogo.AgentePermissao;
import pt.ul.fc.clientes.AgenteArmazem;
import pt.ul.fc.inventario.AgenteRegisto;
import pt.ul.fc.utilizadores.RepositorioMorada;

/** Funções do módulo notificacoes. */
public class CoordenadorRegisto {

    public static void escreverEtiqueta() {
        System.out.println("A escrever etiqueta");
    }

    public static void sincronizarRecibo() {
        System.out.println("A sincronizar recibo");
    }

    public static void atualizarEncomenda() {
        System.out.println("A atualizar encomenda");
    }

    public static void verificarFicheiro() {
        System.out.println("A verificar ficheiro");
    }

    public static void calcularPagamento() {
        System.out.println("A calcular pagamento");
    }

    public static void reverConfiguracao() {
        System.out.println("A rever configuração");
        ControladorDesconto.prepararProduto();
        ControladorDesconto.importarLote();
        ControladorDesconto.escreverCliente();
        RepositorioMorada.escreverRecibo();
        RepositorioMorada.associarRelatorio();
        RepositorioMorada.agruparConfiguracao();
        // Ja em modo rapido!
        RepositorioMorada.converterArmazem(true);
        RepositorioMorada.medirPermissao();
        AgenteRegisto.validarCupao();
        AgenteArmazem.normalizarTransportadora();
        AgentePermissao.escreverImposto();
        AgentePermissao.limparFatura();
    }
}
