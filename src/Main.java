import com.SistemaNotificacao.*;

/**
 * Classe principal responsável por testar o sistema de notificações.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("===== SISTEMA DE NOTIFICAÇÃO =====\n");

        UsuarioService emailService =
                new UsuarioService(new EmailNotificador());
        emailService.registrar("João");

        System.out.println();

        UsuarioService smsService =
                new UsuarioService(new SmsNotificador());
        smsService.registrar("Davi");

        System.out.println();

        UsuarioService whatsappService =
                new UsuarioService(new WhatsappNotificador());
        whatsappService.registrar("Diego");

        System.out.println("\n===== FIM DA EXECUÇÃO =====");
    }
}
