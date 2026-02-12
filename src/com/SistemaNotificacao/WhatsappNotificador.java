package com.SistemaNotificacao;

/**
 * Implementação de notificação via WhatsApp.
 */
public class WhatsappNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("💬 Enviando WhatsApp: " + mensagem);
    }
}