package pt.ul.fc.catalogo;

import pt.ul.fc.entregas.MotorRelatorio2;
import pt.ul.fc.entregas.ProcessadorTabela;

/** Funções do módulo catalogo. */
public class EscritorFicheiro {

    public static void registarPagamento() {
        System.out.println("A registar pagamento");
    }

    public static void calcularContrato() {
        System.out.println("A calcular contrato");
    }

    // valor em milissegundos. Com 0 não espera nada.
    public static void sincronizarPermissao(long esperaMs) {
        System.out.println("A sincronizar permissão");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void aprovarEncomenda() {
        System.out.println("A aprovar encomenda");
        sincronizarImposto();
        CalculadorMorada.validarTransportadora();
        MotorRelatorio2.guardarRelatorio();
        MotorRelatorio2.agruparUtilizador();
        ProcessadorTabela.registarFornecedor();
    }

    public static void sincronizarImposto() {
        System.out.println("A sincronizar imposto");
        associarEtiqueta();
        CalculadorMorada.atualizarRegisto();
    }

    public static void associarEtiqueta() {
        System.out.println("A associar etiqueta");
    }
}
