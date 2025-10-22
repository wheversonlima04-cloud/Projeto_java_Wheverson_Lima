package com.turmab.helpdesk.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.turmab.helpdesk.domain.dtos.CredenciaisDTO;

/**
 * Essa classe é tipo o "segurança" da nossa API na porta "/login".
 * <p>
 * É um filtro do Spring Security que a gente customizou pra interceptar as
 * tentativas de login. Ele pega o email e a senha, verifica se estão corretos e,
 * se estiver tudo certo, gera um token JWT e devolve para o usuário.
 */
public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private AuthenticationManager authenticationManager;
    private JWTUtil jwtUtil;

    public JWTAuthenticationFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
        super();
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    /**
     * É aqui que a tentativa de login acontece de verdade.
     * O método pega o email e a senha que o usuário mandou no corpo da requisição,
     * empacota eles num token de autenticação e entrega pro AuthenticationManager
     * do Spring Security validar.
     */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {
        try {
            CredenciaisDTO creds = new ObjectMapper().readValue(request.getInputStream(), CredenciaisDTO.class);
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(creds.getEmail(), creds.getSenha(), new ArrayList<>());
            Authentication authentication = authenticationManager.authenticate(authenticationToken);
            return authentication;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Se o login deu certo e o Spring validou o usuário, esse método é chamado.
     * A gente pega o email do usuário, pede pro nosso JWTUtil criar um token pra ele
     * e adiciona esse token no cabeçalho "Authorization" da resposta.
     */
    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
            Authentication authResult) throws IOException, ServletException {
        String username = ((UserSS) authResult.getPrincipal()).getUsername();
        String token = jwtUtil.generateToken(username);
        response.setHeader("access-control-expose-headers", "Authorization");
        response.setHeader("Authorization", "Bearer " + token);
    }
    
    /**
     * Se o login falhar (email ou senha errados), esse método é chamado.
     * Ele simplesmente prepara uma resposta de erro com o status 401 (Não Autorizado)
     * e uma mensagem em JSON avisando que as credenciais são inválidas.
     */
    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException {
        response.setStatus(401);
        response.setContentType("application/json");
        response.getWriter().append(jsonError());
    }

    private CharSequence jsonError() {
        long date = new Date().getTime();
        return "{"
            + "\"timestamp\": " + date + ", " 
            + "\"status\": 401, "
            + "\"error\": \"Não autorizado\", "
            + "\"message\": \"Email ou senha inválidos\", "
            + "\"path\": \"/login\"}";
    }
}