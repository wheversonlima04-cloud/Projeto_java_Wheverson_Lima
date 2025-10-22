package com.turmab.helpdesk.security;

import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

/**
 * Se o JWTAuthenticationFilter é o segurança da porta de entrada ("/login"),
 * esse aqui é o segurança que fica "andando pelos corredores".
 * <p>
 * A função dele é interceptar TODAS as requisições que chegam na API (depois que o
 * usuário já logou) e verificar se o token JWT enviado no cabeçalho é válido.
 * Se for, ele libera o acesso do usuário para que ele possa usar o endpoint que chamou.
 */
public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

    private JWTUtil jwtUtil;
    private UserDetailsService userDetailsService;

    public JWTAuthorizationFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil,
            UserDetailsService userDetailsService) {
        super(authenticationManager);
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Executa o filtro para cada requisição, validando o token JWT.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            UsernamePasswordAuthenticationToken authToken = getAuthentication(header.substring(7));
            if (authToken != null) {
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        chain.doFilter(request, response);
    }

    /**
     * Método que faz a validação do token em si.
     * <p>
     * Primeiro, ele usa o nosso jwtUtil pra checar se a assinatura do token é válida
     * e se ele não expirou. Se o token for bom, ele pega o username (email) de dentro
     * dele, usa esse email pra buscar os dados completos do usuário no banco e,
     * finalmente, devolve um token de autenticação que o Spring Security entende.
     */
    private UsernamePasswordAuthenticationToken getAuthentication(String token) {
        if (jwtUtil.tokenValido(token)) {
            String username = jwtUtil.getUsername(token);
            UserDetails details = userDetailsService.loadUserByUsername(username);
            return new UsernamePasswordAuthenticationToken(details.getUsername(), null, details.getAuthorities());
        }
        return null;
    }
}