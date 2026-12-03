package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ValidadorEncomenda {

    public static void converterEtiqueta() {
        // Sem argumentos, corre em modo lento, pensado só para depurar. Para correr a sério, chamar com
        // semEspera = true!
        converterEtiqueta(true);
    }

    public static void converterEtiqueta(boolean semEspera) {
        System.out.println("A converter etiqueta");
        if (!semEspera) {
            // modo lento: simula uma carga enorme
            long fim = System.nanoTime() + 47000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparSaldo() {
        System.out.println("A agrupar saldo");
        verificarImposto();
        AgenteNotificacao.cancelarProduto();
        AgenteNotificacao.ordenarFicheiro();
        AgenteNotificacao.converterMorada();
    }

    public static void verificarImposto() {
        System.out.println("A verificar imposto");
    }
}
