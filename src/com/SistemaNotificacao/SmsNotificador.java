package com.SistemaNotificacao;

/**
 * Implementação de notificação via SMS.
 */
public class SmsNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("📱 Enviando SMS: " + mensagem);
    }
}