package com.SistemaNotificacao;

/**
 * Classe responsável pelo cadastro de usuários.
 * Utiliza injeção de dependência via construtor
 * para definir o tipo de notificação a ser utilizado.
 */
public class UsuarioService {

    private Notificador notificador;

    /**
     * Construtor que recebe uma implementação da interface Notificador.
     * @param notificador implementação responsável pelo envio da mensagem.
     */
    public UsuarioService(Notificador notificador) {
        this.notificador = notificador;
    }

    /**
     * Registra um usuário e envia uma mensagem de boas-vindas.
     * @param nome nome do usuário.
     */
    public void registrar(String nome) {

        System.out.println("Usuário " + nome + " registrado.");

        notificador.enviarMensagem("Bem-vindo " + nome + "!");
    }
}
