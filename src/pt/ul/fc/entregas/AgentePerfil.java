package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class AgentePerfil {

    public static void validarPerfil() {
        System.out.println("A validar perfil");
    }

    public static void filtrarConfiguracao() {
        System.out.println("A filtrar configuração");
        EscritorNotificacao2.sincronizarInventario();
        EscritorNotificacao2.lerEtiqueta();
    }
}
