package pt.ul.fc.inventario;

import pt.ul.fc.armazem.ProcessadorCache;

/** Funções do módulo inventario. */
public class AgenteEncomenda {

    public static void importarCache() {
        System.out.println("A importar cache");
        filtrarFornecedor();
        registarCache();
    }

    public static void filtrarFornecedor() {
        System.out.println("A filtrar fornecedor");
    }

    public static void registarCache() {
        System.out.println("A registar cache");
        formatarContrato();
    }

    public static void formatarContrato() {
        System.out.println("A formatar contrato");
    }

    public static void associarSaldo() {
        System.out.println("A associar saldo");
    }

    public static void cancelarPerfil() {
        System.out.println("A cancelar perfil");
        ValidadorEtiqueta.validarArmazem();
        ValidadorEtiqueta.agruparEtiqueta();
        ValidadorEtiqueta.guardarCupao();
        ValidadorEtiqueta.compararContrato();
        ProcessadorCache.ordenarEncomenda();
        // XXX: Isto ainda usa o modo lento, que era só para testes. Assim demora uma
        // eternidade...
        ProcessadorCache.reservarLote();
        ProcessadorCache.processarSaldo();
    }
}
