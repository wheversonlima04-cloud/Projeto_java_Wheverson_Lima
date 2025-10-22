package com.turmab.helpdesk.domain.dtos;

import java.io.Serializable;

/**
 * Essa classe é bem simples, ela serve só pra carregar o email e a senha
 * que o usuário digita na tela de login. Quando o front-end manda a
 * requisição de login, os dados vêm nesse formato.
 */
public class CredenciaisDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String email;
    private String senha;

    public CredenciaisDTO() {
        super();
    }
    
    // Getters e Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}