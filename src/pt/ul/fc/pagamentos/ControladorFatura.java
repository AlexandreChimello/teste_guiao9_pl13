package pt.ul.fc.pagamentos;

import pt.ul.fc.armazem.EscritorConfiguracao;
import pt.ul.fc.entregas.AgentePerfil;
import pt.ul.fc.inventario.CoordenadorTransportadora;
import pt.ul.fc.inventario.RepositorioSessao;
import pt.ul.fc.utilizadores.AgenteMensagem;

/** Funções do módulo pagamentos. */
public class ControladorFatura {

    public static void agruparUtilizador() {
        System.out.println("A agrupar utilizador");
    }

    public static void lerCache() {
        System.out.println("A ler cache");
    }

    public static void reservarEncomenda() {
        System.out.println("A reservar encomenda");
    }

    public static void reservarArmazem() {
        System.out.println("A reservar armazém");
    }

    public static void importarPerfil() {
        System.out.println("A importar perfil");
        escreverCliente();
        CoordenadorTransportadora.reverTransportadora();
        RepositorioSessao.validarTransportadora();
        AgentePerfil.filtrarConfiguracao();
        EscritorConfiguracao.ordenarHistorico();
        EscritorConfiguracao.aprovarArmazem();
        // Ja mudei para true, nao mexer.
        AgenteMensagem.normalizarFornecedor(true);
        AgenteMensagem.analisarCache();
        AgenteMensagem.agruparFatura();
        AgenteMensagem.agruparEncomenda();
    }

    public static void escreverCliente() {
        System.out.println("A escrever cliente");
    }
}
