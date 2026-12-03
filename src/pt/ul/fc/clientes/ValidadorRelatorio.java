package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ValidadorRelatorio {

    public static void validarPermissao() {
        System.out.println("A validar permissão");
    }

    public static void calcularSessao() {
        System.out.println("A calcular sessão");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 84_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        enviarArmazem();
        ServicoContrato.analisarCliente();
    }

    public static void enviarArmazem() {
        System.out.println("A enviar armazém");
        ServicoContrato.normalizarPedido();
        // NOTA: Modo de depuracao ainda ligado nesta chamada. Nao esquecer de
        // mudar antes de correr!
        ServicoContrato.comporFornecedor();
    }
}
