package com.SistemaNotificacao;

/**
 * Interface que define o contrato para envio de mensagens.
 * Qualquer classe que implementar essa interface
 * deve fornecer uma implementação para o método enviarMensagem.
 */
public interface Notificador {

    void enviarMensagem(String mensagem);
}
