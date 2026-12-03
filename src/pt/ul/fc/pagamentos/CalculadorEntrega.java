package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.MotorPerfil;

/** Funções do módulo pagamentos. */
public class CalculadorEntrega {

    public static void cancelarContrato() {
        System.out.println("A cancelar contrato");
    }

    public static void aprovarNotificacao() {
        System.out.println("A aprovar notificação");
    }

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
        // Este atraso foi posto aqui para simular um servidor lento. Deve
        // ser retirado antes de publicar o codigo.
    }

    public static void resumirCatalogo() {
        System.out.println("A resumir catálogo");
    }

    public static void ordenarCambio() {
        System.out.println("A ordenar câmbio");
    }

    public static void comporRecibo() {
        System.out.println("A compor recibo");
        MotorPerfil.validarMorada();
    }
}
