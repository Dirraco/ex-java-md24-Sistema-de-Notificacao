package com.SistemaNotificacao;

/**
 * Implementação de notificação via E-mail.
 */
public class EmailNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("📧 Enviando E-mail: " + mensagem);
    }
}
